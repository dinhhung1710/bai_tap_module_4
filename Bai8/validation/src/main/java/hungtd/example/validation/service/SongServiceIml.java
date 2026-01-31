package hungtd.example.validation.service;

import hungtd.example.validation.dto.SongDTO;
import hungtd.example.validation.entity.Song;
import hungtd.example.validation.entity.User;
import hungtd.example.validation.repository.ISongRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class SongServiceIml implements ISongService{

    @Autowired
    ISongRepository songRepository;

    @Override
    public List<Song> findAll() {
        return songRepository.findAll();
    }

    @Override
    public Song save(SongDTO songDTO) {
        Song entity=new Song();
        entity.setId(songDTO.getId());
        entity.setNameSong(songDTO.getNameSong());
        entity.setArtist(songDTO.getArtist());
        entity.setGenre(songDTO.getGenre());
        return songRepository.save(entity);
    }

    @Override
    public Song findById(int id) {
        return songRepository.findById(id).orElse(null);
    }
}
