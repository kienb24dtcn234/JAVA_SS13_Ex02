package re.homework.model.entity;

// 1. Vì sao phải có @Id?
// @Id là khóa chính để định danh duy nhất mỗi entity trong DB
// Giúp Hibernate quản lý dữ liệu (thêm, sửa, xóa)
// Nếu thiếu → Hibernate không xác định được bản ghi → lỗi khi chạy

// 2. Đổi tên bảng khác tên class
// Dùng @Table(name = "medicines") để map class → bảng mong muốn
// Tránh việc Hibernate tự lấy tên class làm tên bảng
// Có thể dùng @Column(name = "...") để đổi tên cột tương ứng

import jakarta.persistence.*;


@Entity
@Table(name = "medicines") // đúng quy định Database
public class Medicine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "unit", nullable = false)
    private String unit;

    // Constructor rỗng (bắt buộc cho Hibernate)
    public Medicine() {
    }

    public Medicine(String name, String unit) {
        this.name = name;
        this.unit = unit;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getUnit() {
        return unit;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }
}