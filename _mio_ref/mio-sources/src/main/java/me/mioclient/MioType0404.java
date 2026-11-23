package me.mioclient;

class MioType0404 {
   MioEnum1266 m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX;
   MioEnum1285 m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7 = MioEnum1285.COVERED;

   public MioType0404(MioEnum1266 var1) {
      this.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX = var1;
   }

   public MioEnum1145 m$$XNHy0LILfVUSlfvYRGyliitz7BoAu2OWwCQ8XHcCG1glKrlV0qQUOMegEEUJ9koTwZIDkeu3CuRME2IpsYrwKYu6KQEdwAes0(int var1) {
      return switch (MioTypeEnumSwitches.m$$fRccH2LSJkW0f32uAXhNXB4WhMGwgGA8BTYxRqr7jFxIn6ngWDpuVYehO8dU7VseBt1TnGW0CqPSUol5EEyRgiaXJ0UYOIpkr[this.m$$Fy5Y1nS95rXZdWoeZV4jlaD59tfIKYVmZOjgb2fm5zXIXv7YYv66TdhazG6Pu3Ogs3caQNrIA1911HQgOiQSvT8oNVOqbb5L7
         .ordinal()]) {
         case 1 -> MioEnum1145.UNCOVERED;
         case 2 -> MioEnum1145.FLAG;
         case 3 -> MioEnum1145.BOMB_BLEW;
         case 4 -> {
            switch (MioTypeEnumSwitches.m$$qFBcJtN0C6RZs7H7Mzs9EABKi7nXvYUc2kyT7rI175VVkpYekAq3EL2xxlnWOJpZih4s5zo1fgrLcug9ZQAR6vFChUggEzD8q[this.m$$U05uTi96mGkb8dZP3n9CzdqQIPHillvB29FvX8kIIQpBZC8VNyzuebcfhKCmy0eDl1LsGzjpKXsWzmEYWyQ9FneYXE8HIPfzX
               .ordinal()]) {
               case 1:
                  yield MioEnum1145.BOMB;
               case 2:
                  yield MioEnum1145.EMPTY;
               case 3:
                  yield MioEnum1145.ONE;
               case 4:
                  yield MioEnum1145.TWO;
               case 5:
                  yield MioEnum1145.THREE;
               case 6:
                  yield MioEnum1145.FOUR;
               case 7:
                  yield MioEnum1145.FIVE;
               case 8:
                  yield MioEnum1145.SIX;
               case 9:
                  yield MioEnum1145.SEVEN;
               case 10:
                  yield MioEnum1145.EIGHT;
               default:
                  throw new MatchException(null, null);
            }
         }
         default -> throw new MatchException(null, null);
      };
   }
}
