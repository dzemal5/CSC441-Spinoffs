const params = new URLSearchParams(window.location.search);
const itemId = params.get("id");

const detailsView = document.querySelector("#details-view");
const detailsStatus = document.querySelector("#details-status");

function setStatus(message, isError = false) {
  if (!detailsStatus) return;
  detailsStatus.textContent = message;
  detailsStatus.classList.toggle("error", isError);
}

function renderItem(item) {
  if (!detailsView) return;
  detailsView.innerHTML = "";

  if (item.title) {
    document.title = item.title;
  }

  if (item.image_url) {
    const photo = document.createElement("img");
    photo.className = "detail-photo";
    photo.src = item.image_url;
    photo.alt = item.title || "Showcase item image";
    detailsView.appendChild(photo);
  }

  const title = document.createElement("h1");
  title.textContent = item.title || "Untitled";
  detailsView.appendChild(title);

  if (item.category) {
    const category = document.createElement("p");
    category.className = "detail-category";
    category.textContent = "Genres: " + item.category;
    detailsView.appendChild(category);
  }

  if (item.release_year) {
    const releaseYear = document.createElement("p");
    releaseYear.className = "detail-release-year";
    releaseYear.textContent = "Release Year: " + item.release_year;
    detailsView.appendChild(releaseYear);
  }

  if (item.media_type) {
    const mediaType = document.createElement("p");
    mediaType.className = "detail-media-type";
    mediaType.textContent = "Media Type: " + item.media_type;
    detailsView.appendChild(mediaType);
  }

  if (item.description) {
    const description = document.createElement("p");
    description.className = "detail-description";
    description.textContent = item.description;
    detailsView.appendChild(description);
  }
}

async function loadItemDetails() {
  if (!itemId) {
    setStatus("No item ID provided in the URL.", true);
    return;
  }

  setStatus("Loading item details...");

  try {
    const endpoint =
      SHOWCASE_CONFIG.url +
      "/rest/v1/titles?id=eq." +
      encodeURIComponent(itemId) +
      "&select=*";

    const response = await fetch(endpoint, {
      headers: {
        apikey: SHOWCASE_CONFIG.key,
        Authorization: `Bearer ${SHOWCASE_CONFIG.key}`,
      },
    });

    if (!response.ok) {
      throw new Error("Request failed " + response.status);
    }

    const rows = await response.json();
    if (!Array.isArray(rows) || rows.length == 0) {
      setStatus("Item not found.", true);
      return;
    }

    setStatus("");
    renderItem(rows[0]);

    detailsStatus.textContent = rows.length ? "Loaded successfully." : "No items yet.";
  } catch (error) {
    setStatus("Could not load the item details. " + error.message, true);
  }
}

loadItemDetails();
