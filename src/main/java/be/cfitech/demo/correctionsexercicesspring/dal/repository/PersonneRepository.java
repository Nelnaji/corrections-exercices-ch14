package be.cfitech.demo.correctionsexercicesspring.dal.repository;

import be.cfitech.demo.correctionsexercicesspring.dl.entity.Personne;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonneRepository extends JpaRepository<Personne, Long>{

}