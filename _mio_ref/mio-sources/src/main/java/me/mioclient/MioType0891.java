package me.mioclient;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.util.math.MathHelper;

public class MioType0891 implements VertexConsumer {
   static float m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1;
   static float m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg;
   static float m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5;
   private static final float[] m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ = new float[4];
   private static final float[] m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM = new float[(
         (-1144380846 ^ MioType0891.protectionSeed) - (MioType0891.protectionSeed & 65535) << 7
            | (-1144380846 ^ MioType0891.protectionSeed) - (MioType0891.protectionSeed & 65535) >>> 25
      )
      ^ MioType0891.protectionSeed << 8];
   private static final float[] m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ = new float[(
            (int)(50287L - (MioType0891.protectionSeed >>> 16 & 65535) - (MioType0891.protectionSeed & 65535)) & 65535
         )
         << 16
      | (int)(41505L - (MioType0891.protectionSeed >>> 16 & 65535) + (MioType0891.protectionSeed & 65535)) & 65535];
   private static final float[] m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf = new float[-231248282
      ^ MioType0891.protectionSeed << 2
      ^ MioType0891.protectionSeed >>> 1
      ^ MioType0891.protectionSeed << 1];
   private static final float[] m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g = new float[(
         41571 ^ MioType0891.protectionSeed & 65535
      )
      - (MioType0891.protectionSeed >> 16 & 65535)];
   private int m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE = 0;
   private static int protectionSeed;

   public VertexConsumer vertex(float var1, float var2, float var3) {
      m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE] = var1;
      m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE] = var2;
      m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE] = var3;
      this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE++;
      if (ChamsModule.m$$Abu9IVPX9Wa9aObA9GGVRSwqQnoyPzeUKbCBj1dhgos5Tr6WUIhwU1SQWbsieCz9DmJNXGdYNnEk70AZs2CM2J2rxBJJSl0P7) {
         return this;
      }

      if (this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE
         == (((int)(4393L - (protectionSeed & 65535)) & 65535) << 16 | (int)((protectionSeed >>> 16 & 65535) - 45890L) & 65535)) {
         if (MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
            .m$$sICfySJ5Oegm7HcmkANFVDTpn6eZPpVRuichVUTtGQptBpFlCJz2AL6eqZnyQpD8yj7NrH8KSrx8kI4dOev4ZalkbJ7U7rAbg()) {
            MioType0318.m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi
               .vertex(
                  m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                     + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[0],
                  m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                     + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[0],
                  m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                     + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[0]
               )
               .color(this.m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e());
            MioType0318.m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi
               .vertex(
                  m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                     + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[1],
                  m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                     + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[1],
                  m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                     + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[1]
               )
               .color(this.m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e());
            MioType0318.m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi
               .vertex(
                  m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                     + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[(
                           (-2099052924 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-2099052924 ^ protectionSeed ^ protectionSeed << 1) << 29
                        )
                        ^ protectionSeed
                        ^ protectionSeed >>> 1],
                  m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                     + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[-1287295218
                           - (protectionSeed & 65535)
                           + (protectionSeed >>> 16 & 65535)
                        ^ protectionSeed],
                  m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                     + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                              (int)(50287L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535
                           )
                           << 16
                        | (int)(50289L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535]
               )
               .color(this.m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e());
            MioType0318.m$$T4SN0f8vDQgyC835i0nOikfpnYXxYQPb4pL6WjhlTdQYfAGjAx8fAaj3IWpNMiSw7787KdQogmrMjcnWVrUniGUPKd9pE5pRi
               .vertex(
                  m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                     + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[-231248287
                        ^ protectionSeed << 2
                        ^ protectionSeed >>> 1
                        ^ protectionSeed << 1],
                  m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                     + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(
                           (-1245044142 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1245044142 ^ protectionSeed) - (protectionSeed & 65535) >>> 25
                        )
                        ^ protectionSeed << 8],
                  m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                     + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                              45894 ^ protectionSeed >>> 16 & 65535
                           )
                           << 16
                        | 4396 - (protectionSeed & 65535) & 65535]
               )
               .color(this.m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e());
         }

         if (MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
            .m$$ZKwtuJf4w0hXEcIqwbxi1dtXoRTeyr6NXkgFzO8Ey2KFPSm5vkbzKaTAVWyneuILGtqmnHC7qzOyLZ1G335F7SQKBEYssFmqy()) {
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[0],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[0],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[0],
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[1],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[1],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[1]
            );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[1],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[1],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[1],
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[-1287295218
                        - (protectionSeed & 65535)
                        + (protectionSeed >>> 16 & 65535)
                     ^ protectionSeed],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(45894 ^ protectionSeed >>> 16 & 65535)
                        << 16
                     | 4395 - (protectionSeed & 65535) & 65535],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                        (-218957705 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13
                           | (-218957705 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19
                     )
                     ^ protectionSeed >>> 8]
            );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[(41 ^ protectionSeed & 0xFF) << 24
                     | (17 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (70 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 177 ^ protectionSeed >>> 24 & 0xFF],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(
                        (-1211489710 ^ protectionSeed) - (protectionSeed & 65535) << 7 | (-1211489710 ^ protectionSeed) - (protectionSeed & 65535) >>> 25
                     )
                     ^ protectionSeed << 8],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                        (-2099052924 ^ protectionSeed ^ protectionSeed << 1) >>> 3 | (-2099052924 ^ protectionSeed ^ protectionSeed << 1) << 29
                     )
                     ^ protectionSeed
                     ^ protectionSeed >>> 1],
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[(
                           (int)(50287L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535
                        )
                        << 16
                     | (int)(50288L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(41 ^ protectionSeed & 0xFF) << 24
                     | (17 ^ protectionSeed >>> 8 & 0xFF) << 16
                     | (70 ^ protectionSeed >>> 16 & 0xFF) << 8
                     | 176 ^ protectionSeed >>> 24 & 0xFF],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                        (-218965897 ^ protectionSeed << 3) - (protectionSeed & 65535) >>> 13
                           | (-218965897 ^ protectionSeed << 3) - (protectionSeed & 65535) << 19
                     )
                     ^ protectionSeed >>> 8]
            );
            this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[0],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[0],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[0],
               m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
                  + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[0],
               m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
                  + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[0],
               m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
                  + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[0]
            );
         }

         this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE = 0;
      }

      return this;
   }

   public VertexConsumer color(int var1, int var2, int var3, int var4) {
      return this;
   }

   public VertexConsumer color(int var1) {
      return this;
   }

   public VertexConsumer texture(float var1, float var2) {
      if (!ChamsModule.m$$Abu9IVPX9Wa9aObA9GGVRSwqQnoyPzeUKbCBj1dhgos5Tr6WUIhwU1SQWbsieCz9DmJNXGdYNnEk70AZs2CM2J2rxBJJSl0P7) {
         return this;
      }

      m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf[this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE
         - 1] = var1;
      m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g[this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE
         - 1] = var2;
      if (this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE
         == ((45894 ^ protectionSeed >>> 16 & 65535) << 16 | 4397 - (protectionSeed & 65535) & 65535)) {
         this.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
               .m$$ROS6XTf41b9K4vOuQPfA4s2n54uBD6ei9OyaWVxqopEujhRxz2tQQcWJqPJMOheuqOcaB2lnin2StsgoEGByRRoVLJPgIAngl()
               .m$$yDARdLx4jDcicPnsMtq0rvfFSuWn5rx7TLIZqJAZRJf4KI6sN85yV8jBYuBmLJ5HgDfRetKy4P2fwBeVtw5ao5kD71DJDGd5S()
         );
         this.m$$M5zFHW0RWOwfDLn59iOGO4BYxUC7ndO3x5pgdg9mDHMDhcBqP2HnsqzfeU4h7JBwWfhZ3aO2TC5caCEmMuDCN9jnHlvIQHVkE = 0;
      }

      return this;
   }

   public VertexConsumer overlay(int var1, int var2) {
      return this;
   }

   public VertexConsumer light(int var1, int var2) {
      return this;
   }

   public VertexConsumer normal(float var1, float var2, float var3) {
      return this;
   }

   public VertexConsumer lineWidth(float var1) {
      return this;
   }

   private int m$$PXHNFU9m1zGkMHgkif7iIj4D0mbPL9nllmYs468HMoQWqyrfe3KJ4yxsQXKld3krZTHPdQwOHuJpl6fdnSZxTZKI3hhzAqG6e() {
      return MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
         .m$$mCLcgQl9w3ezwAPhRKp6IQ0jT6l0E0m0CSwXkxMfkA8k19snZ2HVXFczjmlgYgumttQwHWrw2UdUQdqa3vuuzzchxqjF4gb2W()
         .hashCode();
   }

   private int m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ() {
      return MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
         .m$$GUIVcnrfe0iqpdwrCzgelXCSfm9QgWcEoBFJ0QZEC10pT2pco3atwcJg1hSqawh6LLrK0veIwOIffFmeAnwknSBlZu9RYlw6T()
         .hashCode();
   }

   private void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(VertexConsumer var1) {
      var1.vertex(
            m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
               + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[0],
            m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
               + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[0],
            m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
               + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[0]
         )
         .texture(
            m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf[0],
            m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g[0]
         );
      var1.vertex(
            m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
               + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[1],
            m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
               + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[1],
            m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
               + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[1]
         )
         .texture(
            m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf[1],
            m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g[1]
         );
      var1.vertex(
            m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
               + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[(-1287252695 ^ protectionSeed)
                     >>> (protectionSeed & 31)
                  | (-1287252695 ^ protectionSeed) << 32 - (protectionSeed & 31)],
            m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
               + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(41 ^ protectionSeed & 0xFF) << 24
                  | (17 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (70 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 177 ^ protectionSeed >>> 24 & 0xFF],
            m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
               + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[(
                        (int)(50287L - (protectionSeed & 65535)) ^ protectionSeed >>> 16 & 65535 & 65535
                     )
                     << 16
                  | (int)(50289L - (protectionSeed >>> 16 & 65535)) ^ protectionSeed & 65535 & 65535]
         )
         .texture(
            m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf[(
                     (int)(50287L - (protectionSeed >>> 16 & 65535) - (protectionSeed & 65535)) & 65535
                  )
                  << 16
               | (int)(41503L - (protectionSeed >>> 16 & 65535) + (protectionSeed & 65535)) & 65535],
            m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g[(
                  (-1500338775 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1500338775 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16]
         );
      var1.vertex(
            m$$D3MwW7mzXjp96Q90RPicA5I7Awn7l6TGyNlIjw0i7PinSQm1635O125E0yaALGnAeFNRPi7iULmsGAT77tQgKY3tEFwnbxYo1
               + m$$BmPmpT6BI5OMDh0ZUDAUlGnDCvWnmHTHlXlteVFA3NfbGYGNqXvDQQDYyzJLSnXD1781ZSnAqY9VeuiWJkd8nmP5neEheFhgJ[-231248287
                  ^ protectionSeed << 2
                  ^ protectionSeed >>> 1
                  ^ protectionSeed << 1],
            m$$Gs79FzXDsR8wvnH1p6Hyfyy7sChNt72CqrUDeYiXf9U4FwGLToOsIBezolnzmvm8j9dTuci4raui4wAkxR58WDMC3ifLwAOOg
               + m$$dCNgyy41Tfg2dwvkhzgFBGObuIEIrYUtOqRJvg15gYQDr07OzAy8yDlczAxw5mFvIPiiOjpveDrby5OtrFdM8sVkfqhcTRSYM[(41 ^ protectionSeed & 0xFF) << 24
                  | (17 ^ protectionSeed >>> 8 & 0xFF) << 16
                  | (70 ^ protectionSeed >>> 16 & 0xFF) << 8
                  | 176 ^ protectionSeed >>> 24 & 0xFF],
            m$$eFjvgrkSjpT63bwqWx6GJw7H5vzuwiEiVdzYRKWqiAipxPxzMFdQHXlg9QoGXsLFExLkraLyIZkOgHRqUg8TRM7Tb4En3KcI5
               + m$$j7XR9ABrAatC6U742Ng0JOxzpQFzs8f22W1FDNfGZHdrJEgT7J7hKTDzLFzhgh0IvoiJR70qbe0V8OalezR01jW2LMhu53syQ[-1287253718 ^ protectionSeed]
         )
         .texture(
            m$$gQY1dZg9jiZYZspmxd5EN1QHDOdH6RL3sxsNHak7S3uu5zNsTt8rvQoukTd4QN4yI3pHDQS8kmPJKcDrqdwxRWoHhAWe1ZWjf[(
                  (-1500336727 ^ protectionSeed << 7) - (protectionSeed & 65535) >>> 11 | (-1500336727 ^ protectionSeed << 7) - (protectionSeed & 65535) << 21
               )
               ^ protectionSeed >>> 16],
            m$$2I6Go5CDYTvXnsaP6FqOytoEz2o21h1PN0TeHdZHh96k0iLG9QSp1t3vFQRUrf4TlgpJbgm9bo20HpM400rxXARkclUil4y4g[(45894 ^ protectionSeed >>> 16 & 65535) << 16
               | 4396 - (protectionSeed & 65535) & 65535]
         );
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      float var1, float var2, float var3, float var4, float var5, float var6
   ) {
      float var7 = var4 - var1;
      float var8 = var5 - var2;
      float var9 = var6 - var3;
      float var10 = MathHelper.sqrt(var7 * var7 + var8 * var8 + var9 * var9);
      if (!(var10 < 1.0E-6F)) {
         float var11 = var7 / var10;
         float var12 = var8 / var10;
         float var13 = var9 / var10;
         MioType0318.m$$G1WffHmjg5qUygaCcVrSBDHp8dTaE7WeIhQjMJUTtiaV2mBORq5LAyCMaPOi7PR2Zh1MNZSg6QxEAm8uVlyUjKrwC8cKMMQKw
            .vertex(var1, var2, var3)
            .normal(var11, var12, var13)
            .lineWidth(
               MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
                  .m$$CH9Smuzyq0GP5tV8xpgmCwKfFk87JFSixrXHhC1z0REgqmlEedX4tx0WCZ5nxZtRWXP12Q6dwoC1JmJpSKxXRVfIMziWKYxlT()
            )
            .color(this.m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ());
         MioType0318.m$$G1WffHmjg5qUygaCcVrSBDHp8dTaE7WeIhQjMJUTtiaV2mBORq5LAyCMaPOi7PR2Zh1MNZSg6QxEAm8uVlyUjKrwC8cKMMQKw
            .vertex(var4, var5, var6)
            .normal(var11, var12, var13)
            .lineWidth(
               MioType0318.m$$EzsGhMH5uGspnxEAHaAOntjTxZlOd4ieFithtPYfUxnejsbdSP6ttN9x4Lgi9Jccqwm7Hj5UWbS70UqJRx39L2AkUt7bZvS08
                  .m$$CH9Smuzyq0GP5tV8xpgmCwKfFk87JFSixrXHhC1z0REgqmlEedX4tx0WCZ5nxZtRWXP12Q6dwoC1JmJpSKxXRVfIMziWKYxlT()
            )
            .color(this.m$$oppCw9G7ZZlV1Vc5iJWePrCcLKvZ6ROjPTM8YC5LdzQ6X4oaAf9FBA8mWOPMRAMrrh2ZOiNnLMsHiegEllaKsgLyBDK7HegoQ());
      }
   }
}
