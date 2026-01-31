package hungtd.example.validation.service;

import hungtd.example.validation.dto.SongDTO;
import hungtd.example.validation.entity.Song;

import java.util.List;

public interface ISongService {
    List<Song> findAll();
    Song save(SongDTO songDTO);
    Song findById(int id);
}
