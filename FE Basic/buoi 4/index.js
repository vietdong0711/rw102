var idUpdate = -1; // id cần update
var URL = "http://localhost:8080/api/v1/accounts";
var page = 1; // trang hiện tại
var sortOrder = "asc"; // mặc định là sắp xếp tăng dần
var sortColumn = ""; // cột đang được sắp xếp
var sort = "";
// Lưu dữ liệu bản dịch hiện tại để dùng cho thông báo và nội dung tạo động.
var translations = {};

// áp dụng cho toàn bộ api call bằng ajax
$.ajaxSetup({
    beforeSend: function (xhr) {
        var loginInfor = JSON.parse(localStorage.getItem("loginInfor"));
        var language = localStorage.getItem("lang") || "vi";
        xhr.setRequestHeader("Authorization", "Bearer " + loginInfor.token);
        xhr.setRequestHeader("Accept-Language", language);
    },
});

// hiên thị danh sách account
loadTable(); //1
loadDepartments(); //1
loadPositions(); //1
loadLanguage(); //1

function checkRole() {
    // lấy dc role
    var loginInfor = JSON.parse(localStorage.getItem("loginInfor"));
    if (loginInfor.role == "ADMIN") {
        $("[data-role='ADMIN']").show();
    } else {
        $("[data-role='ADMIN']").hide();
    }
}
// hiện icon theo giá trị của theme trong localStorage
//  = light hoặc chưa tồn tại       icon mặt trời
//  = dark                          icon mặt trăng
var theme = localStorage.getItem("theme");

if (theme === "dark") {
    $("#themeId").append(
        '<i class="fa fa-moon-o" style="font-size: 24px"></i>',
    );
    $("html").attr("data-theme", "dark");
} else {
    $("#themeId").append('<i class="fa fa-sun-o" style="font-size: 24px"></i>');
    $("html").attr("data-theme", "light");
}

$("#search").click(function (e) {
    loadTable(null); // load lại danh sách account từ trang 1
});

// Lưu lựa chọn ngôn ngữ để giữ nguyên sau khi tải lại trang, rồi áp dụng bản dịch.
function changeLanguage(lang) {
    lang = lang === "vi" ? "vi" : "en";
    localStorage.setItem("lang", lang); // Update the selected language in localStorage
    $("html").attr("lang", lang);
    loadLanguage();
}

// load text tương ứng vào từng vị trí có data-lang theo file locale tương ứng
function loadLanguage() {
    // Đọc file locale đã chọn (mặc định là tiếng Việt) và áp dụng theo key data-lang.
    var language = localStorage.getItem("lang") || "vi";
    $.getJSON("locales/" + language + ".json")
        .done(function (data) {
            translations = data;
            $("html").attr("lang", language);
            $("[data-lang]").each(function () {
                var keyPath = $(this).attr("data-lang").split("."); //account.fullname
                var value = data;

                // Đi lần lượt qua key lồng nhau, ví dụ account.fullname.
                for (var i = 0; i < keyPath.length; i++) {
                    if (
                        value === null ||
                        typeof value !== "object" ||
                        !Object.prototype.hasOwnProperty.call(value, keyPath[i])
                    ) {
                        value = undefined;
                        break;
                    }
                    value = value[keyPath[i]];
                }

                if (typeof value === "string") {
                    // Giảm cỡ chữ cho bản dịch dài để hạn chế ảnh hưởng layout.
                    $(this)
                        .text(value)
                        .addClass("i18n-text")
                        .toggleClass("i18n-long", value.length > 14);
                }
            });
            // Dịch cả tooltip, các giá trị của chúng được khai báo bằng data-lang-title.
            $("[data-lang-title]").each(function () {
                var value = getTranslation($(this).attr("data-lang-title"));
                if (typeof value === "string") {
                    $(this).attr("title", value);
                }
            });
        })
        .fail(function (request, status, error) {
            console.error(
                "Unable to load language file:",
                language,
                error || status,
            );
        });
}

function getTranslation(key) {
    // Tra cứu một key i18n cho nội dung được tạo động hoặc thông báo.
    var value = translations;
    var keyPath = key.split(".");

    // Trả lại key nếu không tìm thấy để không che giấu lỗi thiếu bản dịch.
    for (var i = 0; i < keyPath.length; i++) {
        if (
            value === null ||
            typeof value !== "object" ||
            !Object.prototype.hasOwnProperty.call(value, keyPath[i])
        ) {
            return key;
        }
        value = value[keyPath[i]];
    }

    return typeof value === "string" ? value : key;
}

function loadDepartments() {
    // call api để lấy danh sách department
    $.ajax({
        type: "GET",
        url: "http://localhost:8080/api/v1/departments",
        dataType: "JSON",
        success: function (response) {
            $("#inputDepartmentName").empty();
            for (var i = 0; i < response.length; i++) {
                $("#inputDepartmentName").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
            // load ở tìm kiếm
            $("#inputSearchDepartment").empty();
            $("#inputSearchDepartment").append(
                `<option value="0">All</option>`,
            );
            for (var i = 0; i < response.length; i++) {
                $("#inputSearchDepartment").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
        },
    });
}

function loadPositions() {
    // call api để lấy danh sách position
    $.ajax({
        type: "GET",
        url: "http://localhost:8080/api/v1/positions",
        dataType: "JSON",
        success: function (response) {
            $("#inputPositionName").empty();
            for (var i = 0; i < response.length; i++) {
                $("#inputPositionName").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
            // load ở tìm kiếm
            // load ở tìm kiếm
            $("#inputSearchPosition").empty();
            $("#inputSearchPosition").append(`<option value="0">All</option>`);
            for (var i = 0; i < response.length; i++) {
                $("#inputSearchPosition").append(
                    `<option value="${response[i].id}">${response[i].name}</option>`,
                );
            }
        },
    });
}

// jqclick
$("#themeId").click(function (e) {
    var currentTheme = localStorage.getItem("theme");
    if (currentTheme === "light" || currentTheme == null) {
        // thay đổi css cho html để đổi màu theo theme
        $("html").attr("data-theme", "dark");
        // update gtri cho theme trong localStorage
        localStorage.setItem("theme", "dark");

        // đổi icon ở màn hình
        $("#themeId").empty();
        $("#themeId").append(
            '<i class="fa fa-moon-o" style="font-size: 24px"></i>',
        );
    } else if (currentTheme === "dark") {
        // thay đổi css cho html để đổi màu theo theme
        $("html").attr("data-theme", "light");
        // update gtri cho theme trong localStorage
        localStorage.setItem("theme", "light");

        // đổi icon ở màn hình
        $("#themeId").empty();
        $("#themeId").append(
            '<i class="fa fa-sun-o" style="font-size: 24px"></i>',
        );
    }
});

// hiên thị danh sách account
function loadTable(v_page) {
    var filteredAccounts = [];
    var urlSearch = URL;
    var size = $("#inputSize").val();
    if (v_page != null) {
        page = v_page;
    }
    var positionId = $("#inputSearchPosition").val();
    var departmentId = $("#inputSearchDepartment").val();
    var email = $("#inputSearchEmail").val().trim();
    var fullName = $("#inputSearchFullName").val().trim();
    var username = $("#inputSearchUsername").val().trim();
    // if (email.length < 6 || email.length > 100) {
    //     email = "";
    // }
    urlSearch =
        URL +
        `?page=${page}&size=${size}&sort=${sort}&positionId=${positionId}&departmentId=${departmentId}&email=${email}&fullName=${fullName}&username=${username}`;
    $.ajax({
        type: "GET",
        url: urlSearch,
        dataType: "JSON",
        success: function (response) {
            //response: dữ liệu trả ra(kết quả)
            filteredAccounts = response.content; // lấy ra danh sách account từ response
            $(".account-table-body").empty(); // xóa hết nội dung trong tbody
            // hiển thị danh sách account ra màn hình
            for (var i = 0; i < filteredAccounts.length; i++) {
                $(".account-table-body").append(`<tr>
                            <td>${filteredAccounts[i].id}</td>s
                            <td>${filteredAccounts[i].username}</td>
                            <td>${filteredAccounts[i].email}</td>
                            <td>${filteredAccounts[i].fullName}</td>
                            <td>${filteredAccounts[i].departmentName != null ? filteredAccounts[i].departmentName : "-"}</td>
                            <td>${filteredAccounts[i].positionName != null ? filteredAccounts[i].positionName : "-"}</td>
                            <td >
                                <a class="btn btn-warning" data-toggle="modal" href="#modal-id" onclick="editAccount(${filteredAccounts[i].id})" data-role="ADMIN">
                                    <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>
                                </a>
                                <button type="button" class="btn btn-danger" onclick="deleteAccount(${filteredAccounts[i].id})" data-role="ADMIN">
                                    <span class="glyphicon glyphicon-trash" aria-hidden="true"></span>
                                </button>
                            </td>
                        </tr>`);
            }
            // hiển thị phân trang
            $(".pagination").empty();
            $(".pagination").append(
                `<li><a href="#" onclick="loadTable(${page - 1})">&laquo;</a></li>`,
            );
            for (let i = 0; i < response.totalPages; i++) {
                $(".pagination").append(
                    `<li><a href="#" onclick="loadTable(${i + 1})">${i + 1}</a></li>`,
                );
            }
            $(".pagination").append(
                `<li><a href="#" onclick="loadTable(${page + 1})">&raquo;</a></li>`,
            );

            // hien thi size
            $("#inputSize").val(response.size);
            checkRole();
        },
    });
}

// khi thay đổi size thì load lại danh sách account
// jqchange
$("#inputSize").change(function (e) {
    loadTable(1); // load lại danh sách account từ trang 1
});

$("th").click(function (e) {
    var colName = $(this).text();
    if (sortColumn != $(this).attr("id")) {
        // click vào cột lần đầu tiên thì sắp xếp tăng dần
        sortOrder = "asc";
        sortColumn = $(this).attr("id");
    } else {
        // click vào cột lần thứ 2 thì sắp xếp giảm dần
        sortOrder = sortOrder === "asc" ? "desc" : "asc";
    }
    $(this).empty(); // xóa hết nội dung trong th
    $(".sort-icon").hide(); // ẩn hết icon sắp xếp
    $(this).append(colName); // thêm lại tên cột
    $(this).append(`<span
                class="sort-icon glyphicon glyphicon-triangle-${sortOrder === "asc" ? "top" : "bottom"}"
                aria-hidden="true"
            ></span>`);
    sort = sortColumn + "," + sortOrder;
    loadTable(null);
});

function deleteAccount(id) {
    var confirm = window.confirm(getTranslation("account.confirmDelete"));
    if (confirm) {
        // call API để xóa dữ liệu
        $.ajax({
            type: "DELETE",
            url: URL + "/" + id,
            // dataType: "JSON",
            success: function (response) {
                loadTable(); // load lại danh sách account
                alert(getTranslation("account.deleteAccountSuccess"));
            },
            error: function (err) {
                if (err.responseJSON.status == "403") {
                    alert("Bạn không có quyền xóa");
                } else {
                    alert(err.responseJSON.message);
                }
            },
        });
    }
}

function validateAccountForm() {
    // Bỏ khoảng trắng đầu/cuối trước khi kiểm tra để không tính chúng vào độ dài.
    var username = $("#inputUsername").val().trim();
    var fullName = $("#inputFullName").val().trim();
    var email = $("#inputEmail").val().trim();

    // Dừng ở lỗi đầu tiên để báo đúng trường cần sửa.
    if (username.length < 6 || username.length > 100) {
        alert(getTranslation("account.usernameLength"));
        return false;
    }
    if (fullName.length < 6 || fullName.length > 100) {
        alert(getTranslation("account.fullNameLength"));
        return false;
    }
    if (email.length < 6 || email.length > 100) {
        alert(getTranslation("account.emailLength"));
        return false;
    }
    // Kiểm tra email có phần tên, ký tự @ và tên miền.
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)) {
        alert(getTranslation("account.emailFormat"));
        return false;
    }

    return true;
}

function create() {
    // - lấy dữ liệu từ các ô input
    var v_username = $("#inputUsername").val().trim();
    var v_email = $("#inputEmail").val().trim();
    var v_fullName = $("#inputFullName").val().trim();
    var v_departmentId = $("#inputDepartmentName").val();
    var v_positionId = $("#inputPositionName").val();

    // - tạo ra 1 object  JS
    var newAccount = {
        username: v_username,
        email: v_email,
        fullName: v_fullName,
        departmentId: v_departmentId,
        positionId: v_positionId,
    };

    // - call api tạo account   JSON
    $.ajax({
        type: "POST",
        url: URL,
        headers: {
            "Accept-Language": localStorage.getItem("lang") || "vi",
        },
        data: JSON.stringify(newAccount), // chuyên object to json
        contentType: "application/json",
        success: function (response) {
            // - reset lại các ô input
            resetModal();

            // - đóng modal đi
            $("#modal-id").modal("hide");

            // - gọi đến function loadTable để hiển thị lại ds
            loadTable();

            // thong báo tạo thành công
            alert(getTranslation("account.createAccountSuccess"));
        },
        error: function (err) {
            // thong báo tạo thành công
            alert(err.responseJSON.message);
        },
    });
}

function editAccount(id) {
    idUpdate = id; // lưu lại id cần update
    // call api để tìm ra account tương ứng
    $.ajax({
        type: "GET",
        url: URL + "/" + id,
        dataType: "JSON",
        success: function (response) {
            // tồn tại
            $("#inputUsername").val(response.username);
            $("#inputEmail").val(response.email);
            $("#inputFullName").val(response.fullName);
            $("#inputDepartmentName").val(response.departmentId);
            $("#inputPositionName").val(response.positionId);
        },
        error: function (err) {
            // ko tồn tại
            alert(getTranslation("account.accountNotFound"));
            $("#modal-id").modal("hide");
            loadTable();
        },
    });
}

function update() {
    // - lấy dữ liệu từ các ô input
    var v_username = $("#inputUsername").val().trim();
    var v_email = $("#inputEmail").val().trim();
    var v_fullName = $("#inputFullName").val().trim();
    var v_departmentId = $("#inputDepartmentName").val();
    var v_positionId = $("#inputPositionName").val();

    var updateAccount = {
        username: v_username,
        email: v_email,
        fullName: v_fullName,
        departmentId: v_departmentId,
        positionId: v_positionId,
    };

    // call API update account
    $.ajax({
        type: "PUT",
        url: URL + "/" + idUpdate,
        data: JSON.stringify(updateAccount),
        contentType: "application/json",
        success: function (response) {
            // - reset lại các ô input
            resetModal();

            // - đóng modal đi
            $("#modal-id").modal("hide");

            // thong báo tạo thành công
            alert(getTranslation("account.updateAccountSuccess"));

            // - gọi đến function loadTable để hiển thị lại ds
            loadTable();
        },
    });
}

function resetModal() {
    $("#inputUsername").val("");
    $("#inputEmail").val("");
    $("#inputFullName").val("");
    loadDepartments();
    loadPositions();
    idUpdate = -1; // reset lại idUpdate
}

// khi đóng modal thì reset lại các ô input
$("#modal-id").on("hidden.bs.modal", function () {
    resetModal();
});

// khi mở modal thì hien thị title tương ứng Create/Update account
$("#modal-id").on("show.bs.modal", function () {
    // Tiêu đề modal thay đổi theo chế độ tạo/cập nhật và ngôn ngữ hiện tại.
    var titleKey =
        idUpdate === -1 ? "account.createAccount" : "account.updateAccount";
    var title = getTranslation(titleKey);
    $(".modal-title")
        .attr("data-lang", titleKey)
        .text(title)
        .addClass("i18n-text")
        .toggleClass("i18n-long", title.length > 14);
});

// create + update
function save() {
    // Dùng chung validation trước khi gửi yêu cầu tạo hoặc cập nhật.
    if (!validateAccountForm()) {
        return;
    }

    if (idUpdate === -1) {
        create();
    } else {
        update();
    }
}
