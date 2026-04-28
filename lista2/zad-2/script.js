document.addEventListener("DOMContentLoaded", () => {

    const form = document.getElementById("dataForm");
    const tbody = document.querySelector("#packTable tbody");
    const sumBox = document.getElementById("sum");
    const search = document.getElementById("search");

    const fields = {
        n: document.getElementById("n"),
        x: document.getElementById("x"),
        y: document.getElementById("y"),
        z: document.getElementById("z")
    };

    const volume = (a, b, c) => (a * b * c) / 1_000_000;

    const updateSum = () => {
        let total = 0;

        [...tbody.rows].forEach(r => {
            if (r.style.display !== "none") {
                total += +r.dataset.v;
            }
        });

        sumBox.textContent = total.toFixed(2);
    };

    const insertRow = (n, x, y, z) => {
        const v = volume(x, y, z);

        const row = tbody.insertRow();
        row.dataset.v = v;

        [n, x, y, z, v.toFixed(2)].forEach((val, i) => {
            const cell = row.insertCell();
            cell.textContent = val;
            if (i > 0) cell.classList.add("r");
        });

        updateSum();
    };

    form.addEventListener("submit", e => {
        e.preventDefault();

        if (!form.checkValidity()) {
            form.classList.add("was-validated");
            return;
        }

        insertRow(
            fields.n.value,
            +fields.x.value,
            +fields.y.value,
            +fields.z.value
        );

        form.reset();
        form.classList.remove("was-validated");
    });

    form.addEventListener("reset", () => {
        form.classList.remove("was-validated");
    });

    search.addEventListener("input", () => {
        const txt = search.value.toLowerCase();

        [...tbody.rows].forEach(r => {
            r.style.display = r.cells[0].textContent.toLowerCase().includes(txt)
                ? ""
                : "none";
        });

        updateSum();
    });
});