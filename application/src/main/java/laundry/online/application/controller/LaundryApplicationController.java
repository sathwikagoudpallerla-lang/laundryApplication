package laundry.online.application.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import laundry.online.application.service.LaundryApplicationService;
import laundry.online.application.vo.OrderVo;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/order")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")

public class LaundryApplicationController {
	private final LaundryApplicationService laundryApplicationService;
	
@PostMapping
	public OrderVo createOrder(@RequestBody OrderVo vo) {
		return laundryApplicationService.createOrder(vo);

	}

	@GetMapping
	public List<OrderVo> getOrders() {
		return laundryApplicationService.getAllOrder();
	}

	@PutMapping("/{id}/status")
	public OrderVo updateStatus(@PathVariable Long id, @RequestParam String status) {
		return laundryApplicationService.updateStatus(id, status);
	}

	@GetMapping("/dashboard")
	public Map<String, Object> dashboard() {
		return laundryApplicationService.getDashboard();
	}
}
