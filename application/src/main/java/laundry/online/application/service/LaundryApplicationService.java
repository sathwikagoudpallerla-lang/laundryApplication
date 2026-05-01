package laundry.online.application.service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import laundry.online.application.entity.OrderItems;
import laundry.online.application.entity.Orders;
import laundry.online.application.repository.OrderRepository;
import laundry.online.application.vo.OrderItemVo;
import laundry.online.application.vo.OrderVo;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LaundryApplicationService {
	private final OrderRepository orderRepository;

	public OrderVo createOrder(OrderVo vo) {
		Orders order = new Orders();
		order.setCustomerName(vo.getCustomerName());
		order.setPhone(vo.getPhone());
		order.setStatus(vo.getStatus());
		order.setCreatedAt(OffsetDateTime.now());
		if (vo.getStatus() == null) {
		    order.setStatus("RECEIVED");
		} else {
		    order.setStatus(vo.getStatus());
		}
		double total = 0;
		List<OrderItems> items = new ArrayList<>();

		for (OrderItemVo item : vo.getOrderItemsVo()) {
			OrderItems orderItem = new OrderItems();
			orderItem.setGarmentType(item.getGarmentType());
			orderItem.setPrice(item.getPrice());
			orderItem.setQuantity(item.getQuantity());
			total += item.getQuantity() * item.getPrice();
			orderItem.setOrder(order);
			items.add(orderItem);
		}
		order.setTotalAmount(total);
		order.setItems(items);
		orderRepository.save(order);
		OrderVo orderVo = new OrderVo();
		orderVo.setId(order.getId());
		orderVo.setCustomerName(order.getCustomerName());
		orderVo.setCreatedAt(order.getCreatedAt());
		orderVo.setPhone(order.getPhone());
		orderVo.setStatus(order.getStatus());
		orderVo.setTotalAmount(order.getTotalAmount());
		List<OrderItemVo> itemVoList = new ArrayList<>();
		for (OrderItems item : order.getItems()) {
			OrderItemVo itemVos = new OrderItemVo();
			itemVos.setId(item.getId());
			itemVos.setGarmentType(item.getGarmentType());
			itemVos.setPrice(item.getPrice());
			itemVos.setQuantity(item.getQuantity());
			itemVoList.add(itemVos);
		}
		orderVo.setOrderItemsVo(itemVoList);
		return orderVo;

	}

	public List<OrderVo> getAllOrder() {
		List<Orders> order = orderRepository.findAll();
		List<OrderVo> vos = new ArrayList<>();
		for (Orders orders : order) {
			OrderVo vo = new OrderVo();
			vo.setId(orders.getId());
			vo.setCustomerName(orders.getCustomerName());
			vo.setCreatedAt(orders.getCreatedAt());
			vo.setPhone(orders.getPhone());
			vo.setTotalAmount(orders.getTotalAmount());
			vo.setStatus(orders.getStatus());
			List<OrderItemVo> itemsList = new ArrayList<>();
			for (OrderItems items : orders.getItems()) {
				OrderItemVo itemVo = new OrderItemVo();
				itemVo.setId(items.getId());
				itemVo.setPrice(items.getPrice());
				itemVo.setQuantity(items.getQuantity());
				itemVo.setGarmentType(items.getGarmentType());
				itemsList.add(itemVo);
			}
			vo.setOrderItemsVo(itemsList);
			vos.add(vo);

		}
		return vos;

	}

	public OrderVo updateStatus(Long id, String status) {
		Orders order = orderRepository.findById(id).orElseThrow();
		order.setStatus(status);
		orderRepository.updateStatus(status, OffsetDateTime.now(), id);
		OrderVo vo = new OrderVo();
		vo.setId(id);
		vo.setCustomerName(order.getCustomerName());
		vo.setCreatedAt(order.getCreatedAt());
		vo.setPhone(order.getPhone());
		vo.setStatus(status);
		List<OrderItemVo> itemVoList = new ArrayList<>();
		for (OrderItems item : order.getItems()) {
			OrderItemVo itemvo = new OrderItemVo();
			itemvo.setId(item.getId());
			itemvo.setGarmentType(item.getGarmentType());
			itemvo.setPrice(item.getPrice());
			itemvo.setQuantity(item.getQuantity());
			itemVoList.add(itemvo);
		}
		vo.setOrderItemsVo(itemVoList);
		return vo;
	}

	public Map<String, Object> getDashboard() {
		List<Orders> orders = orderRepository.findAll();

		Map<String, Long> statusCount = orders.stream()
				.collect(Collectors.groupingBy(Orders::getStatus, Collectors.counting()));

		double revenue = orders.stream().mapToDouble(Orders::getTotalAmount).sum();

		Map<String, Object> res = new HashMap<>();
		res.put("totalOrders", orders.size());
		res.put("totalRevenue", revenue);
		res.put("statusData", statusCount);

		return res;
	}
}
