package dev.d3epy.fridge.service;
import dev.d3epy.fridge.model.Food;
import dev.d3epy.fridge.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public List<Food> getAll() {return foodRepository.findAll();}
    public Food save(Food food) {return foodRepository.save(food);}
    public void delete(Long id){foodRepository.deleteById(id);}

}
