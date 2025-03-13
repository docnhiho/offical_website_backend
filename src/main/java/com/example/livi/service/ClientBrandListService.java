package com.example.livi.service;

import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.livi.model.ClientBrandList;
import com.example.livi.repository.ClientBrandListRepository;

@Service
public class ClientBrandListService {
	@Autowired
	private ClientBrandListRepository clientBrandListRepository;

	public List<ClientBrandList> getBrandLists() {
		return clientBrandListRepository.findAll();
	}

	public ClientBrandList getBrandListById(int id) {
		return clientBrandListRepository.findById(id).orElseThrow(() -> new RuntimeException("Page not found"));
	}

	public ClientBrandList addClientBrandList(ClientBrandList clientBrandList, byte[] fileBytes) {
		String base64Image = Base64.getEncoder().encodeToString(fileBytes);
		clientBrandList.setImage(base64Image);
		return clientBrandListRepository.save(clientBrandList);

	}
	
	
	public ClientBrandList updateBrandList(int id, ClientBrandList clientBrandList, byte[] fileBytes) {
		String base64Image = fileBytes != null && fileBytes.length > 0 ? Base64.getEncoder().encodeToString(fileBytes)
				: null;
		Optional<ClientBrandList> optional = clientBrandListRepository.findById(id);
		if (optional.isPresent()) {
			ClientBrandList existingEntity = optional.get();
			if (clientBrandList.getLang() != null) {
				existingEntity.setLang(clientBrandList.getLang());
			}
			if (clientBrandList.getClientBrandType() != null) {
				existingEntity.setClientBrandType(clientBrandList.getClientBrandType());
			}
			if (clientBrandList.getName() != null) {
				existingEntity.setName(clientBrandList.getName());
			}
			if (clientBrandList.getLink() != null) {
				existingEntity.setLink(clientBrandList.getLink());
			}
			if (clientBrandList.getNote() != null) {
				existingEntity.setNote(clientBrandList.getNote());
			}
			if (base64Image != null && !base64Image.equals(existingEntity.getImage())) {
				existingEntity.setImage(base64Image);
			}
			return clientBrandListRepository.save(existingEntity);
		} else {
			throw new IllegalArgumentException("AboutAwardRecognition not found with ID " + id);
		}
	}

	public void deleteClientBrandList(int id) {
		if (!clientBrandListRepository.existsById(id)) {
			throw new RuntimeException("Banner not found with id: " + id);
		}
		clientBrandListRepository.deleteById(id);
	}
}
