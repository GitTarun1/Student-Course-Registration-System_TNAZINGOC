// Shared JavaScript utility for SCRS SaaS Dashboard

// 1. Injected HTML Elements for Toast & Confirm
document.addEventListener("DOMContentLoaded", () => {
    // Inject Toast Container
    if (!document.getElementById("saasToastContainer")) {
        const toastContainer = document.createElement("div");
        toastContainer.id = "saasToastContainer";
        toastContainer.className = "saas-toast-container";
        document.body.appendChild(toastContainer);
    }

    // Inject Confirm Modal
    if (!document.getElementById("saasConfirmOverlay")) {
        const confirmOverlay = document.createElement("div");
        confirmOverlay.id = "saasConfirmOverlay";
        confirmOverlay.className = "saas-confirm-overlay";
        confirmOverlay.innerHTML = `
            <div class="saas-confirm-card">
                <div class="saas-confirm-icon"><i class="bi bi-exclamation-triangle-fill"></i></div>
                <h4 class="saas-confirm-title" id="saasConfirmTitle">Confirm Action</h4>
                <p class="saas-confirm-text" id="saasConfirmText">Are you sure you want to proceed?</p>
                <div class="saas-confirm-buttons">
                    <button class="saas-confirm-btn saas-confirm-btn-cancel" id="saasConfirmBtnCancel">Cancel</button>
                    <button class="saas-confirm-btn saas-confirm-btn-confirm" id="saasConfirmBtnConfirm">Confirm</button>
                </div>
            </div>
        `;
        document.body.appendChild(confirmOverlay);
    }

    // Initialize notification UI if elements are present
    updateNotificationUI();

    // Start background simulation of notifications (every 45 seconds)
    setInterval(simulateNotification, 45000);
});

// 2. Toast System
function showToast(message, type = "success", duration = 4000) {
    const container = document.getElementById("saasToastContainer");
    if (!container) return;

    let iconClass = "bi-check-circle-fill";
    if (type === "warning") {
        iconClass = "bi-exclamation-triangle-fill";
    } else if (type === "error") {
        iconClass = "bi-x-circle-fill";
    } else if (type === "info") {
        iconClass = "bi-info-circle-fill";
    }

    const toast = document.createElement("div");
    toast.className = `saas-toast saas-toast-${type}`;
    toast.innerHTML = `
        <div class="saas-toast-icon"><i class="bi ${iconClass}"></i></div>
        <div class="saas-toast-content">${message}</div>
        <button class="saas-toast-close" onclick="this.parentElement.classList.remove('show'); setTimeout(() => this.parentElement.remove(), 400);"><i class="bi bi-x-lg"></i></button>
    `;

    container.appendChild(toast);
    
    // Trigger animation
    setTimeout(() => {
        toast.classList.add("show");
    }, 50);

    // Auto-destroy
    setTimeout(() => {
        if (toast.parentNode) {
            toast.classList.remove("show");
            setTimeout(() => {
                if (toast.parentNode) {
                    toast.remove();
                }
            }, 400);
        }
    }, duration);
}

// Override native alert()
window.alert = function (message) {
    if (!message) return;
    
    let type = "success";
    const msgLower = message.toLowerCase();
    
    if (msgLower.includes("fail") || msgLower.includes("error") || msgLower.includes("invalid") || msgLower.includes("cannot") || msgLower.includes("undone") || msgLower.includes("failed")) {
        type = "error";
    } else if (msgLower.includes("required") || msgLower.includes("choose") || msgLower.includes("select") || msgLower.includes("warning") || msgLower.includes("fill")) {
        type = "warning";
    } else if (msgLower.includes("welcome") || msgLower.includes("info") || msgLower.includes("telemetry") || msgLower.includes("loading")) {
        type = "info";
    }
    
    showToast(message, type);
};

// 3. Confirm Modal Custom Dialog
let confirmCallback = null;

function showConfirm(message, onConfirm) {
    const overlay = document.getElementById("saasConfirmOverlay");
    const textEl = document.getElementById("saasConfirmText");
    const confirmBtn = document.getElementById("saasConfirmBtnConfirm");
    const cancelBtn = document.getElementById("saasConfirmBtnCancel");
    
    if (!overlay || !textEl || !confirmBtn) {
        // Fallback to native confirm if DOM elements aren't ready
        if (window.confirm(message)) {
            onConfirm();
        }
        return;
    }
    
    textEl.innerText = message;
    confirmCallback = onConfirm;
    
    // Wire up cancel button (use onclick to prevent listener stacking)
    cancelBtn.onclick = hideConfirm;

    // Wire up confirm button — save callback BEFORE hideConfirm() nullifies it
    confirmBtn.onclick = () => {
        const cb = confirmCallback;
        hideConfirm();
        if (cb) cb();
    };
    
    overlay.classList.add("show");
}

function hideConfirm() {
    const overlay = document.getElementById("saasConfirmOverlay");
    if (overlay) {
        overlay.classList.remove("show");
    }
    confirmCallback = null;
}

// 4. Notification Management System
function getNotifications() {
    let notifs = localStorage.getItem("scrsNotifications");
    if (!notifs) {
        notifs = [
            { id: 1, text: "System Boot: SCRS initialized successfully.", type: "success", time: "Just now", read: false },
            { id: 2, text: "Security Warning: Max credit limit is enforced.", type: "warning", time: "1 hour ago", read: false },
            { id: 3, text: "Course Catalog: CS101 (Intro to CS) is now open for enrollment.", type: "info", time: "2 hours ago", read: true }
        ];
        localStorage.setItem("scrsNotifications", JSON.stringify(notifs));
    } else {
        notifs = JSON.parse(notifs);
    }
    return notifs;
}

function saveNotifications(notifs) {
    localStorage.setItem("scrsNotifications", JSON.stringify(notifs));
}

function updateNotificationUI() {
    const badge = document.getElementById("notificationBadge");
    const list = document.getElementById("notificationList");
    if (!badge || !list) return;

    const notifs = getNotifications();
    const unreadCount = notifs.filter(n => !n.read).length;

    if (unreadCount > 0) {
        badge.innerText = unreadCount;
        badge.classList.remove("d-none");
    } else {
        badge.classList.add("d-none");
    }

    list.innerHTML = "";
    if (notifs.length === 0) {
        list.innerHTML = `<li class="p-3 text-center text-secondary small">No notifications</li>`;
        return;
    }

    notifs.forEach(n => {
        let iconClass = "bi-info-circle-fill";
        let typeClass = "notification-item-info";
        if (n.type === "success") {
            iconClass = "bi-check-circle-fill";
            typeClass = "notification-item-success";
        } else if (n.type === "warning") {
            iconClass = "bi-exclamation-triangle-fill";
            typeClass = "notification-item-warning";
        }

        const item = document.createElement("li");
        item.className = `notification-item ${n.read ? '' : 'unread'} ${typeClass}`;
        item.innerHTML = `
            <i class="bi ${iconClass} notification-item-icon"></i>
            <div>
                <div class="fw-medium text-white-50" style="font-size: 0.85rem;">${n.text}</div>
                <span class="text-secondary" style="font-size: 0.7rem;">${n.time}</span>
            </div>
        `;
        item.onclick = (e) => {
            e.stopPropagation();
            markAsRead(n.id);
        };
        list.appendChild(item);
    });
}

function markAsRead(id) {
    let notifs = getNotifications();
    notifs = notifs.map(n => n.id === id ? { ...n, read: true } : n);
    saveNotifications(notifs);
    updateNotificationUI();
}

function markAllNotificationsAsRead(e) {
    if (e) {
        e.preventDefault();
        e.stopPropagation();
    }
    let notifs = getNotifications();
    notifs = notifs.map(n => ({ ...n, read: true }));
    saveNotifications(notifs);
    updateNotificationUI();
    showToast("Marked all notifications as read", "info");
}

function simulateNotification() {
    const templates = [
        { text: "Enrollment alert: CS201 (Data Structures) is 90% full.", type: "warning" },
        { text: "Security alert: Course catalog was updated.", type: "info" },
        { text: "New student registration request received.", type: "success" },
        { text: "Database optimization run completed successfully.", type: "success" },
        { text: "Student portal access limits warning.", type: "warning" },
        { text: "System check: all telemetry signals operational.", type: "info" }
    ];
    const template = templates[Math.floor(Math.random() * templates.length)];
    let notifs = getNotifications();
    
    const newId = notifs.length > 0 ? Math.max(...notifs.map(n => n.id)) + 1 : 1;
    const newNotif = {
        id: newId,
        text: template.text,
        type: template.type,
        time: "Just now",
        read: false
    };
    
    notifs.unshift(newNotif);
    if (notifs.length > 15) {
        notifs.pop(); // keep maximum 15 notifications
    }
    
    saveNotifications(notifs);
    updateNotificationUI();
    showToast(template.text, "info");
}

// 5. Skeleton Loaders Helper
function showTableSkeletons(tbodyId, colCount) {
    const tbody = document.getElementById(tbodyId);
    if (!tbody) return;
    
    let html = "";
    for (let r = 0; r < 4; r++) {
        html += `<tr class="skeleton-row">`;
        for (let c = 0; c < colCount; c++) {
            html += `
                <td>
                    <div class="skeleton-pulse" style="height: 20px; border-radius: 4px;"></div>
                </td>
            `;
        }
        html += `</tr>`;
    }
    tbody.innerHTML = html;
}
