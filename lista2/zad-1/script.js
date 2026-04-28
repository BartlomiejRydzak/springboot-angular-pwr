const LIGHT_MIN = 35;
const LIGHT_MAX = 85;

function getLight(val, min, max) {
    if (max === min) return (LIGHT_MIN + LIGHT_MAX) / 2;
    return LIGHT_MIN + ((val - min) / (max - min)) * (LIGHT_MAX - LIGHT_MIN);
}

function updateView(size) {
    const box = document.getElementById("shape");
    const input = document.getElementById("control");

    box.style.width = size + "px";
    box.style.height = size + "px";
    box.style.lineHeight = size + "px";

    const min = +input.min;
    const max = +input.max;

    const light = getLight(size, min, max);
    box.style.background = `hsl(200, 70%, ${light}%)`;

    box.textContent = size + "px";
}

window.addEventListener("load", () => {
    const input = document.getElementById("control");

    input.value = input.min;
    updateView(input.value);

    input.addEventListener("input", e => updateView(e.target.value));

    window.addEventListener("keydown", e => {
        let val = +input.value;

        if (e.key === "ArrowLeft") val -= 10;
        if (e.key === "ArrowRight") val += 10;

        val = Math.max(+input.min, Math.min(+input.max, val));

        if (val != input.value) {
            input.value = val;
            updateView(val);
        }
    });
});