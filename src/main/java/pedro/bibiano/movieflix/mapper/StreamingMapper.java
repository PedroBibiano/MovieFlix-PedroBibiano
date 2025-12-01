package pedro.bibiano.movieflix.mapper;

import lombok.experimental.UtilityClass;
import pedro.bibiano.movieflix.controller.request.StreamingRequest;
import pedro.bibiano.movieflix.controller.response.StreamingResponse;
import pedro.bibiano.movieflix.entity.Streaming;


@UtilityClass
public class StreamingMapper {
    public static Streaming toStreaming(StreamingRequest request){
        return Streaming
                .builder()
                .name(request.name())
                .build();
    }

    public  static StreamingResponse toStreamingResponse(Streaming streaming){
        return StreamingResponse
                .builder()
                .id(streaming.getId())
                .name(streaming.getName())
                .build();
    }
}
