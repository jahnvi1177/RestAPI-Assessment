package com.cg.web;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.cg.entity.Track;
import com.cg.repo.TrackRepository;

@RestController
@RequestMapping("/music")
public class TrackController {

    @Autowired
    private TrackRepository trackRepository;

    
    @PostMapping("/tracks")
    public ResponseEntity<String> addTrack(@RequestBody Track track) {
        trackRepository.save(track);
        return ResponseEntity.status(201).body("Track Added");
        
    }

    
    @GetMapping("/tracks")
    public ResponseEntity<List<Track>> getTracks() {
        List<Track> list = trackRepository.findAll();
//        return ResponseEntity.ok(list);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

   
    @GetMapping("/tracks/search")
    public ResponseEntity<List<Track>> getTracksByTitle(@RequestParam String title) {
        List<Track> list = trackRepository.findByTitle(title);
//        return ResponseEntity.ok(list);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

   
    @GetMapping("/tracks/{id}")
    public ResponseEntity<Object> getTrack(@PathVariable Integer id) {
        Optional<Track> track = trackRepository.findById(id);

        if(track.isPresent()) {
			return new ResponseEntity<Object>(track.get(),HttpStatus.OK);
		}else {
			return new ResponseEntity<Object>("Track Not Found", HttpStatus.NOT_FOUND);
		}
//        if (track.isPresent()) {
//            return ResponseEntity.ok(track.get());
//        } else {
//            return ResponseEntity.status(404).body("Track Not Found");
//        }
    }
}