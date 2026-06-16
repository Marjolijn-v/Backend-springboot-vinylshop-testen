package nl.novi.vinylshop.services;

import nl.novi.vinylshop.mappers.AlbumDTOMapper;
import nl.novi.vinylshop.mappers.AlbumExtendedDTOMapper;
import nl.novi.vinylshop.repositories.AlbumRepository;
import nl.novi.vinylshop.repositories.ArtistRepository;
import nl.novi.vinylshop.repositories.GenreRepository;
import nl.novi.vinylshop.repositories.PublisherRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class AlbumServiceTest {

    AlbumService albumService;
    AlbumRepository albumRepository;
    ArtistRepository artistRepository;
    AlbumDTOMapper albumDTOMapper;
    AlbumExtendedDTOMapper albumExtendedDTOMapper;
    PublisherRepository publisherRepository;
    GenreRepository genreRepository;

    public AlbumServiceTest(){
        this.albumRepository = Mockito.mock(AlbumRepository.class);
        this.artistRepository = Mockito.mock(ArtistRepository.class);
        this.albumDTOMapper = Mockito.mock(AlbumDTOMapper.class);
        this.albumExtendedDTOMapper = Mockito.mock(AlbumExtendedDTOMapper.class);
        this.publisherRepository = Mockito.mock(PublisherRepository.class);
        this.genreRepository = Mockito.mock(GenreRepository.class);
        this.albumService = new AlbumService(albumRepository, artistRepository, albumDTOMapper, albumExtendedDTOMapper, publisherRepository, genreRepository);
    }

    @Test
    void findAllAlbums() {
    }
}