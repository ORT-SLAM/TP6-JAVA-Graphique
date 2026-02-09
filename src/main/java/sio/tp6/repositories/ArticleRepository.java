package sio.tp6.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import sio.tp6.entities.Article;

import java.util.HashMap;
import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article,Integer>
{

}
