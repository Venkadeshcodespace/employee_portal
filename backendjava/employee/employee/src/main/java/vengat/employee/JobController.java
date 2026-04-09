package vengat.employee;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/jobs")
public class JobController {

    private final JobRepository repo;

    public JobController(JobRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Job> getAll() {
        return repo.findAll();
    }

    @PostMapping
    public Job add(@RequestBody Job j) {
        return repo.save(j);
    }

    @PutMapping("/{id}")
    public Job update(@PathVariable String id, @RequestBody Job j) {
        j.setId(id);
        return repo.save(j);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        repo.deleteById(id);
    }
}