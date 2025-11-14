package net.javaguides.project_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import net.javaguides.project_backend.model.AddressModel;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AddressDTO {
	private Integer id;
	private String details;
	private String ward;
	private String province;

	public static AddressDTO fromEntity(AddressModel entity) {
		if (entity == null) {
			return new AddressDTO(null, "", "", ""); // Trả về rỗng nếu address là null
		}
		return new AddressDTO(entity.getId(), entity.getDetails(), entity.getWard(), entity.getProvince());
	}
}