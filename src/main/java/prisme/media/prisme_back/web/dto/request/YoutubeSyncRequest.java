package prisme.media.prisme_back.web.dto.request;

import lombok.Data;

/** Corps de requête pour synchroniser les vidéos depuis YouTube (playlist ou chaîne). */
@Data
public class YoutubeSyncRequest {
    /** ID de la playlist YouTube (ex: uploads d'une chaîne) */
    private String playlistId;
    /** ID de la chaîne YouTube (on utilisera sa playlist "uploads") */
    private String channelId;
}
