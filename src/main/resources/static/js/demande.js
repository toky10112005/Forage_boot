function resetSelect(selectElement, placeholderText) {
	if (!selectElement) return;
	selectElement.innerHTML = `<option value="">${placeholderText}</option>`;
}

async function loadOptions(url, selectElement, loadingText, errorText) {
	if (!selectElement) return;

	selectElement.innerHTML = `<option value="">${loadingText}</option>`;

	try {
		const response = await fetch(url, {
			method: "GET",
			headers: {
				"X-Requested-With": "XMLHttpRequest",
			},
		});

		if (!response.ok) {
			throw new Error(`HTTP ${response.status}`);
		}

		const html = await response.text();
		selectElement.innerHTML = html;
	} catch (e) {
		selectElement.innerHTML = `<option value="">${errorText}</option>`;
		console.error(e);
	}
}

document.addEventListener("DOMContentLoaded", () => {
	const contextPath = (window.APP_CONTEXT || "").replace(/\/$/, "");

	const regionSelect = document.getElementById("region");
	const districtSelect = document.getElementById("district");
	const communeSelect = document.getElementById("commune");

	resetSelect(districtSelect, "-- Choisir un district --");
	resetSelect(communeSelect, "-- Choisir une commune --");

	if (!regionSelect || !districtSelect || !communeSelect) return;

	regionSelect.addEventListener("change", async () => {
		const regionId = regionSelect.value;

		resetSelect(communeSelect, "-- Choisir une commune --");
		resetSelect(districtSelect, "-- Choisir un district --");

		if (!regionId) {
			return;
		}

		const url = `${contextPath}/demande/districts?regionId=${encodeURIComponent(regionId)}`;
		await loadOptions(url, districtSelect, "Chargement...", "Erreur de chargement");
	});

	districtSelect.addEventListener("change", async () => {
		const districtId = districtSelect.value;

		resetSelect(communeSelect, "-- Choisir une commune --");

		if (!districtId) {
			return;
		}

		const url = `${contextPath}/demande/communes?districtId=${encodeURIComponent(districtId)}`;
		await loadOptions(url, communeSelect, "Chargement...", "Erreur de chargement");
	});
});
