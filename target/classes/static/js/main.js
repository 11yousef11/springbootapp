document.addEventListener("DOMContentLoaded", function() {
    const successToast = document.getElementById("toast-success");
    const errorToast = document.getElementById("toast-error");

    if (successToast) {
        setTimeout(() => fadeAndRemoveToast("toast-success"), 4000);
    }
    if (errorToast) {
        setTimeout(() => fadeAndRemoveToast("toast-error"), 5000);
    }
});

function fadeAndRemoveToast(toastId) {
    const toast = document.getElementById(toastId);
    if (toast) {
        toast.style.transition = "all 0.4s cubic-bezier(0.16, 1, 0.3, 1)";
        toast.style.opacity = "0";
        toast.style.transform = "translateY(-10px)";
        setTimeout(() => toast.remove(), 400);
    }
}

function closeToast(toastId) {
    fadeAndRemoveToast(toastId);
}

function openModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.add("active");
        document.body.style.overflow = "hidden";
        
        const firstInput = modal.querySelector("input:not([disabled])");
        if (firstInput) {
            setTimeout(() => firstInput.focus(), 100);
        }
    }
}

function closeModal(modalId) {
    const modal = document.getElementById(modalId);
    if (modal) {
        modal.classList.remove("active");
        document.body.style.overflow = "";
    }
}

function closeModalOnOuterClick(event, modalId) {
    if (event.target.id === modalId) {
        closeModal(modalId);
    }
}

function openEditModal(buttonElement) {
    const studentId = buttonElement.getAttribute("data-id");
    const studentName = buttonElement.getAttribute("data-name");
    const studentMajor = buttonElement.getAttribute("data-major");
    const studentGrade = buttonElement.getAttribute("data-grade");

    document.getElementById("edit-id-display").value = studentId;
    document.getElementById("edit-id").value = studentId;
    document.getElementById("edit-name").value = studentName;
    document.getElementById("edit-major").value = studentMajor;
    document.getElementById("edit-grade").value = studentGrade;

    openModal("modal-edit");
}

function filterTable() {
    const searchQuery = document.getElementById("search-input").value.toLowerCase().trim();
    const majorFilter = document.getElementById("filter-major").value;
    const table = document.getElementById("students-table");
    const tbody = table.querySelector("tbody");
    const rows = tbody.querySelectorAll("tr:not(#row-empty):not(.temp-empty-row)");
    
    let visibleRowsCount = 0;

    rows.forEach(row => {
        const idCol = row.querySelector(".col-id").textContent.toLowerCase();
        const nameCol = row.querySelector(".col-name").textContent.toLowerCase();
        const majorCol = row.querySelector(".badge-major").textContent;

        const matchesSearch = idCol.includes(searchQuery) || nameCol.includes(searchQuery) || majorCol.toLowerCase().includes(searchQuery);
        const matchesMajor = majorFilter === "" || majorCol === majorFilter;

        if (matchesSearch && matchesMajor) {
            row.style.display = "";
            visibleRowsCount++;
        } else {
            row.style.display = "none";
        }
    });

    let emptyRow = tbody.querySelector(".temp-empty-row");
    if (emptyRow) {
        emptyRow.remove();
    }

    if (visibleRowsCount === 0 && rows.length > 0) {
        const newEmptyRow = document.createElement("tr");
        newEmptyRow.id = "temp-empty-row";
        newEmptyRow.className = "temp-empty-row";
        newEmptyRow.innerHTML = `
            <td colspan="6" class="empty-state" style="text-align: center; padding: 3rem;">
                <div class="empty-state-icon">
                    <svg viewBox="0 0 24 24" width="32" height="32" stroke="currentColor" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round" fill="none">
                        <circle cx="11" cy="11" r="8"/>
                        <path d="M21 21l-4.35-4.35"/>
                    </svg>
                </div>
                <h4>No results match your filters</h4>
                <p>Try resetting the major dropdown filter or clearing your search text.</p>
            </td>
        `;
        tbody.appendChild(newEmptyRow);
    }
}