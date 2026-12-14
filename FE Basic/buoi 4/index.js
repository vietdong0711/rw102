var idUpdate = -1; // id cần update
var URL = "http://localhost:8080/api/v1/accounts";
var page = 1; // trang hiện tại
var sortOrder = "asc"; // mặc định là sắp xếp tăng dần
var sortColumn = ""; // cột đang được sắp xếp
var sort = "";

// hiên thị danh sách account
loadTable();
loadDepartments();
loadPositions();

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
            $("#inputDepartment").empty();
            $("#inputDepartment").append(`<option value="0">All</option>`);
            for (var i = 0; i < response.length; i++) {
                $("#inputDepartment").append(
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
            $("#inputPosition").empty();
            $("#inputPosition").append(`<option value="0">All</option>`);
            for (var i = 0; i < response.length; i++) {
                $("#inputPosition").append(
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
    var positionId = $("#inputPosition").val();
    var departmentId = $("#inputDepartment").val();
    var email = $("#inputEmail").val();
    var fullName = $("#inputFullName").val();
    var username = $("#inputUsername").val();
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
                            <td>${filteredAccounts[i].id}</td>
                            <td>${filteredAccounts[i].username}</td>
                            <td>${filteredAccounts[i].email}</td>
                            <td>${filteredAccounts[i].fullName}</td>
                            <td>${filteredAccounts[i].departmentName != null ? filteredAccounts[i].departmentName : "-"}</td>
                            <td>${filteredAccounts[i].positionName != null ? filteredAccounts[i].positionName : "-"}</td>
                            <td>
                                <a class="btn btn-warning" data-toggle="modal" href="#modal-id" onclick="editAccount(${filteredAccounts[i].id})">
                                    <span class="glyphicon glyphicon-pencil" aria-hidden="true"></span>
                                </a>
                                <button type="button" class="btn btn-danger" onclick="deleteAccount(${filteredAccounts[i].id})">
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
    var confirm = window.confirm(
        "Bạn có chắc chắn muốn xóa account này không?",
    );
    if (confirm) {
        // call API để xóa dữ liệu
        $.ajax({
            type: "DELETE",
            url: URL + "/" + id,
            // dataType: "JSON",
            success: function (response) {
                loadTable(); // load lại danh sách account
                alert("Delete successfuly!");
            },
        });
    }
}

function create() {
    // - lấy dữ liệu từ các ô input
    var v_username = $("#inputUsername").val();
    var v_email = $("#inputEmail").val();
    var v_fullName = $("#inputFullName").val();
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
            alert("Create account successfully!");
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
            alert("Account not found!");
            $("#modal-id").modal("hide");
            loadTable();
        },
    });
}

function update() {
    // - lấy dữ liệu từ các ô input
    var v_username = $("#inputUsername").val();
    var v_email = $("#inputEmail").val();
    var v_fullName = $("#inputFullName").val();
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
            alert("Update account successfully!");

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
    $(".modal-title").empty(); // xóa hết nội dung trong modal-title
    $(".modal-title").append(
        idUpdate === -1 ? "Create account" : "Update account",
    ); // nếu idUpdate = -1 thì hiển thị Create account, ngược lại hiển thị Update account
});

// create + update
function save() {
    if (idUpdate === -1) {
        create();
    } else {
        update();
    }
}
