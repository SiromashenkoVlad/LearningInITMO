function findXYCorrds(e, cns){
    const coords = cns.getBoundingClientRect()
    const x = (e.clientX - coords.left - cns.width / 2) / space;
    const y = Math.round(-(e.clientY - coords.top - cns.height / 2) / space)
    console.log(x, y, textR.value)
    return [x, y]
}

function sendClickCoords(x, y, r) {
    const form = document.createElement("form")
    form.method = "POST"
    form.action = document.getElementById("form").action

    const fields = { TextX: x, SelectY: y, TextR: r }
    for (const [name, value] of Object.entries(fields)) {
        const input = document.createElement("input")
        input.type = "hidden"
        input.name = name
        input.value = value
        form.appendChild(input)
    }

    document.body.appendChild(form)
    form.submit()
}



function checkCoord(leftBorder, rightBorder, inputLabel){
    const regex = /^-?\d+([.,]\d+)?$/

    var coordX = inputLabel.value;
    if (coordX === "") inputLabel.setCustomValidity("")

    if(coordX.match(regex) == null) {
        inputLabel.setCustomValidity("Введенные данные не являются корректно введённым числом")
        return false
    }
    coordX = coordX.replace(',', '.')
    const [intPart, fracPart = ""] = coordX.split('.');
    const highPart = Number(intPart)
    if (highPart <= leftBorder || highPart >= rightBorder){
        inputLabel.setCustomValidity(`Введенное число не принадлежит диапозону: (${leftBorder}; ${rightBorder})`)
    } else {
        inputLabel.setCustomValidity("")
        return true
    }
    return false
}

function checkSelect(radio, setValuesOfSelect){
    return radio !== null && setValuesOfSelect.has(radio.value);
}

function checkForm(event){
    if (!checkSelect(selectY, setY) || !checkCoord(-5, 5, textX) || !checkCoord(1, 4, textR)){
        event.preventDefault()
        p.innerText = "Одно из значений не корректно"
    }
  else {
    p.innerText = ""}
}

const form = document.getElementById("form");
const textR = document.getElementsByName("TextR")[0]
const textX = document.getElementsByName("TextX")[0]
const selectY = document.getElementsByName("SelectY")[0]
const setY = new Set(['-5', '-4', '-3', '-2', '-1', '0', '1', '2', '3'])

textR.onchange = () => {
    if(checkCoord(1, 4, textR)){
        rawCanvas(Number(textR.value.trim().replace(",", ".")))
    }
}
textX.onchange = () => checkCoord(-5, 5, textX)
selectY.onchange = () => checkSelect(selectY, setY)

canvas.addEventListener("click", function (e){
    [x, y] =findXYCorrds(e, canvas)
    if (checkCoord(1, 4, textR)){
        sendClickCoords(x, y, textR.value)
    }
})

form.addEventListener("submit", checkForm)


const p = document.getElementById("p")

