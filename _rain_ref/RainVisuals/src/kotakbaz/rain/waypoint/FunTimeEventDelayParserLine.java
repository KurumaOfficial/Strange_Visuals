package kotakbaz.rain.waypoint;

public sealed interface FunTimeEventDelayParserLine
        permits FunTimeEventDelayParserLineCoordinates,
                FunTimeEventDelayParserLineEventName,
                FunTimeEventDelayParserLineHeader,
                FunTimeEventDelayParserLineNoActiveEvent,
                FunTimeEventDelayParserLineStatus {}
