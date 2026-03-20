package com.cg.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cg.entity.Track;

public interface TrackRepository extends JpaRepository<Track, Integer> {

    List<Track> findByTitle(String title);
}