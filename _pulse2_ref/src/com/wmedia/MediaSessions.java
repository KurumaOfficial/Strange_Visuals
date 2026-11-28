package com.wmedia;

import aethereal.NativeMethodLookup;
import java.util.List;
import java.util.Optional;

public final class MediaSessions {
   static final MediaSessions EMPTY;
   private final List<MediaSession> sessions;
   private final boolean manual;

   MediaSessions(List<MediaSession> var1, boolean var2) {
      this.compiled$init$34fc678d$1955(var1, var2);
   }

   public native List<MediaSession> getSessions();

   public native boolean isManual();

   public native Optional<MediaSession> getShown();

   @Override
   public native String toString();

   static {
      NativeMethodLookup.lookup(MediaSessions.class, 1825);
      compiled$clinit$34fc678d();
   }
}
