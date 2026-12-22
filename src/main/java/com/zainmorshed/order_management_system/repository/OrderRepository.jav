import org.springframework.data.jpa.repository.JpaRepository;
// JpaRepository gives you built-in database operations such as:
// - save()
// - findById()
// - findAll()
// - deleteById()
// - existsById()
// import org.springframework.stereotype.Repository;

//Order: Your entity class
//Long: The data type of its primary key (id)

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

}