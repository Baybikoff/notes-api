package io.github.baybikoff.notes.web;

import io.github.baybikoff.notes.model.Note;
import io.github.baybikoff.notes.repository.NoteRepository;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class NoteController {

    private final NoteRepository noteRepository;

    @GetMapping
    public List<Note> list(@RequestParam(required = false) String search) {
        if (search != null && !search.isBlank()) {
            return noteRepository.findByTitleContainingIgnoreCase(search.trim());
        }
        return noteRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note> getById(@PathVariable Long id) {
        return noteRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Note> create(@Valid @RequestBody NoteRequest request) {
        Note note = Note.builder()
                .title(request.getTitle())
                .body(request.getBody())
                .build();
        note = noteRepository.save(note);
        return ResponseEntity.status(HttpStatus.CREATED).body(note);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> update(@PathVariable Long id, @Valid @RequestBody NoteRequest request) {
        return noteRepository.findById(id)
                .map(note -> {
                    note.setTitle(request.getTitle());
                    note.setBody(request.getBody());
                    return ResponseEntity.ok(noteRepository.save(note));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!noteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        noteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @lombok.Data
    public static class NoteRequest {
        @NotBlank
        @Size(max = 255)
        private String title;

        @Size(max = 5000)
        private String body;
    }
}
