function findRoute() {

    let start = document.getElementById("start").value.trim();
    let end = document.getElementById("end").value.trim();

    if (start === end) {
        alert("Start and Destination cannot be same");
        return;
    }

    // Approximate distances between capitals
    const cityDistances = {
        "Mumbai": 0,
        "Jaipur": 1150,
        "Lucknow": 1720,
        "Bhopal": 1450,
        "Patna": 2250,
        "Ranchi": 2580,
        "Raipur": 3140,
        "Chandigarh": 1650,
        "Bhubaneswar": 3670,
        "Hyderabad": 3700,
        "Bengaluru": 4270,
        "Chennai": 4620,
        "Thiruvananthapuram": 5350,
        "Kolkata": 4110,
        "Guwahati": 5140
    };

    let distance = Math.abs(
        cityDistances[end] - cityDistances[start]
    );

    let estimatedCost = distance * 8;

    document.getElementById("route").innerHTML =
        "<b>Route:</b> " + start + " → " + end;

    document.getElementById("cost").innerHTML =
        "<b>Distance:</b> " + distance +
        " km<br><b>Estimated Cost:</b> ₹" + estimatedCost;
}