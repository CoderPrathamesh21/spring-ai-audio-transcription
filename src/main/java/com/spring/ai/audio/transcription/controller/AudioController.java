package com.spring.ai.audio.transcription.controller;

import com.spring.ai.audio.transcription.service.AudioService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/audio")
public class AudioController {

    private final AudioService audioService;

    public AudioController(AudioService audioService) {
        this.audioService = audioService;
    }

    @PostMapping("/transcript")
    public ResponseEntity<String> transcribeAudio(
            @Value("${classpath:sample.m4a}") Resource inputAudio
    ) {

        String responseText = audioService.convertAudioToText(inputAudio);
        return ResponseEntity.ok(responseText);
    }

    @PostMapping("/transcript-with-options")
    public ResponseEntity<String> transcribeAudioWithOptions(
            @Value("${classpath:sample.m4a}") Resource inputAudio
    ) {

        String responseText = audioService.convertAudioToTextWithOptions(inputAudio);
        return ResponseEntity.ok(responseText);
    }

    @PostMapping("/speech-to-text")
    public ResponseEntity<String> speechToText(
            @RequestParam(value = "audioFile") MultipartFile audioFile
    ) {

        String responseText = audioService.convertAudioToText(audioFile.getResource());
        return ResponseEntity.ok(responseText);
    }
}
