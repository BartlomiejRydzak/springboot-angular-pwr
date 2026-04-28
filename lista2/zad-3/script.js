class Note {
    constructor(title, content, id = crypto.randomUUID()) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
}

class NotesStore {
    constructor(key) {
        this.key = key;
    }

    load() {
        const raw = localStorage.getItem(this.key);
        if (!raw) return [];
        return JSON.parse(raw).map(n => new Note(n.title, n.content, n.id));
    }

    save(notes) {
        localStorage.setItem(this.key, JSON.stringify(notes));
    }
}

class NotesUI {
    constructor(listEl) {
        this.listEl = listEl;
    }

    render(notes) {
        this.listEl.innerHTML = "";

        notes.forEach(n => {
            const li = document.createElement("li");
            li.className = "list-group-item";
            li.textContent = n.title;
            li.dataset.id = n.id;
            this.listEl.appendChild(li);
        });
    }
}

class App {
    constructor() {
        this.notes = [];
        this.currentId = null;

        this.store = new NotesStore("notes_app");
        this.ui = new NotesUI(document.getElementById("notesList"));

        this.form = document.getElementById("noteForm");
        this.title = document.getElementById("title");
        this.content = document.getElementById("content");

        this.exportBtn = document.getElementById("export");
        this.importBtn = document.getElementById("import");
        this.fileInput = document.getElementById("file");

        this.init();
    }

    init() {
        this.notes = this.store.load();
        this.ui.render(this.notes);
        this.bindEvents();
    }

    bindEvents() {
        this.form.addEventListener("submit", e => this.handleSubmit(e));
        document.getElementById("notesList")
            .addEventListener("click", e => this.selectNote(e));

        this.exportBtn.addEventListener("click", () => this.export());
        this.importBtn.addEventListener("click", () => this.fileInput.click());
        this.fileInput.addEventListener("change", e => this.import(e));
    }

    handleSubmit(e) {
        e.preventDefault();

        if (!this.form.checkValidity()) {
            this.form.classList.add("was-validated");
            return;
        }

        const t = this.title.value.trim();
        const c = this.content.value;

        if (this.currentId) {
            const note = this.notes.find(n => n.id === this.currentId);
            if (note) {
                note.title = t;
                note.content = c;
            }
        } else {
            this.notes.push(new Note(t, c));
        }

        this.store.save(this.notes);
        this.ui.render(this.notes);
        this.resetForm();
    }

    selectNote(e) {
        const id = e.target.dataset.id;
        if (!id) return;

        const note = this.notes.find(n => n.id === id);
        if (!note) return;

        this.title.value = note.title;
        this.content.value = note.content;
        this.currentId = id;
    }

    resetForm() {
        this.form.reset();
        this.form.classList.remove("was-validated");
        this.currentId = null;
    }

    export() {
        if (!this.notes.length) return;

        const blob = new Blob([JSON.stringify(this.notes)], { type: "application/json" });
        const url = URL.createObjectURL(blob);

        const a = document.createElement("a");
        a.href = url;
        a.download = "notes.json";
        a.click();

        URL.revokeObjectURL(url);
    }

    import(e) {
        const file = e.target.files[0];
        if (!file) return;

        const reader = new FileReader();

        reader.onload = ev => {
            try {
                const data = JSON.parse(ev.target.result);
                if (!Array.isArray(data)) return;

                this.notes = data.map(n =>
                    new Note(n.title, n.content, n.id || crypto.randomUUID())
                );

                this.store.save(this.notes);
                this.ui.render(this.notes);
                this.resetForm();

            } catch {}
        };

        reader.readAsText(file);
        e.target.value = null;
    }
}

document.addEventListener("DOMContentLoaded", () => new App());