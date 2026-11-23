package me.mioclient;

import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.ShapeContext;
import net.minecraft.block.AbstractBlock.AbstractBlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityDimensions;
import net.minecraft.entity.EntityPose;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.crash.CrashException;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;

public final class MioType0707 implements MioContract1416 {
   private static final int m$$hUbCrKxJgQxG1qroB6eitOxpID5z7F0ckC3P0QmBd0hHOpkXxzNVlP54lsqJOexvzOdTnNWz2zx7NN9IwPYVhagkU01IMdwta = 80;
   private static final int m$$crlniuPZB0IscDXL9CFVuxgwmjbJYuFXYLaV97EwOAHdoNy1lxu0U2nDzdZUp19nDftQ9Khms7P1UBA72SkRIvFJoZaIaalpC = 3000;
   private static final int m$$QiowCIzeh4sG0HMsbK6eKJDuNlHz2hDIfI9rWJhLP9Ij2JPq47VUuVIugjA5uMWibZYlYQMbMaObRekcrMh8XiKXHNKK6sIuM = 10;
   private static final int m$$8Fc0hTQ0k2BIj3Vyo9DIs1IRaIe1Qom0s7PNlqu8kl3nuomRLmwvzceLNKnLSjhxJLqDHzikeiFgBiU9a2omKGzJS69R3bYQp = 5;
   private static final int m$$G9GqRQk6QPXwwTpervdiWalvhNjNlONeDtNgfvBnxdteVRdC89zijJRBwQHz2saY6HlUR0rhDiAenyVEGmjf9vj6JGD9rElhW = 16;
   private static final double[] m$$ukpEOwMdG8SUWZiccQAPqa2FRTDVS8gF27Y13cpyLdJVAru20Skt5aT9vwcPvzc6ikpNBcoI9ErAULyHv9e1b2t69XN9keWQ2;
   private static final double[] m$$W55TWi4zI0PBRolN4dNNcUqiKWJC6fRHm24xgcEqPRS7M41bXpSop7hoB3LwR69QaNA5L7hATGBJVRxf9vyHiFrZR1jgFXu8L;
   private static final double[] m$$pzNZXwgOONYB4Y1PUXxO2VhqapvRVeqDciERdZoMVZHUEH0OkulIrEehcMo9ub2wXsVVCnEMwd0JlMR4Bo9SX4CZv8utmMmza;
   private static final double m$$JUBPhuia52icFjRxVgN3K14W1eFp8yDe5WS07eELFKCfk8tzJe2NDXbkGzgmyx1yWVW4ws9ShmIdBuhmQYT9tI3FINHcD0unt = 0.1;
   private static final double m$$Es4MdK2rX6pdAk9DGKeVipzVW64UTZZexooWlV9MSLHj9QYSIDn2INWYNQgWD9PEfIUjgmmHYptzFSLv9Mrlqgob66Bp7TuGR = 3.0;
   private static final double m$$DEHJHDzjT3norlSJ42g2EHL4dgW3iXjKUwnoD1ewsAhoFVg1kwXp0yUUFdqTTsuEBugMnhLneERixDJNLRQfYJkmVekCHo3rC = -MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
   private static final double m$$WtgLkjrs58o9a8bXSAyxgoqjqKYXHgRBwlJK4moJSKELcYmlWaqryigJtKnCu76NjaSia3IunKaKaeZQ3LuKu0H5dgdfJ3MKD = 0.85;
   private static final double m$$uNpsKIhZ00mjr15DzOL9ywFImjfK4nzVpnZRBchikerlNIHNPCGyLEPaO4IF4TpFX8MxyFDPCRzuMfQWjp3mm57uG1v2iUesX = 0.15;
   private static final double m$$BdwfGoaAHr39DIzfOetus98k7MVyWZkECmNHEThGY686iOGlhqvitRh2OjzRx5ZrsyMcICGr0JYruQj9MoFmDDFCTIaN6TB9I = 100.0;
   private static final double m$$efUlGeQRm06GuTh4eqYRsJXaBUuNikQc2mriFnAVXuruqaHHch61leSIeyuqfqwRFwW0HBQ8qNGc2xpdbjRrzPumMBM2TAt7p = 1.0;
   private static final double m$$OjKEk1llViEBDxAGwpxduFAj2ccGsD0RjnQ0DZ7OZeotC08WhZm9cDflB2fTIw2qJfFAM5fwlHn0LyfDYXTQShDksR12VW87A = 10.0;
   private static final double m$$aCXXcZm7mJeQEoawTmB8isyJa0OusAQ1hLCucNGEtkgcqr02LtcNwbMxJwAj3KUqQ9PNnoahrgtHjklfUNPPOqx1H5RovRCYO = 1.0;
   private static final int m$$5SIRqvqvD5X6rsCcQBEaqXtJLwraYfTgqIhKhSRLgIN5q5986nq7t5xkdwZehOIkBxhnBEPlxL6mMfX2gQtlKtMuKm1yuiJDs = 6;
   private static final double m$$hYe1zWrZKdlPMZ53JeuOOsN15tINYxPD4BedHeTMWxCKN38SRqjhELigwwTn6iDrNdh4hD0z89X1eFs1OyGh23v6nxNv3RCMX = 0.01;
   private static final Box[] m$$SHBnJiBLdE928i6lpXgv50h2CJG64OYB3Y27Y9D689ZJduxVodo2QkX6SEbEoqWeeaIvMB3aNbMRAwATzAYLonctzvDvDsw69 = new Box[0];
   private final Long2ObjectOpenHashMap m$$oYGi0W6INCBUE06x6lfHDQG5T8qsoucOCAmuKdvMlqNRO9CpgXl057RI0mpw7Qi8eHB1XEuP7DyaxOVeXv9oJTL16gBeVgCtJ = new Long2ObjectOpenHashMap();
   private final Mutable m$$slnClMJekyq4lkSF10p3xTzCzvXYjBOqlD6MbU4diX8pbgLGVa2AdIeUSu4R1p2ixljvrKo54rDdFHgrvkfekrTzpmGYkAF4f = new Mutable();
   private final List m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy = new ArrayList();
   private final List m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH = new ArrayList();
   private ShapeContext m$$lEOvkK0dfpvVGQ8qWNG4oI44vd2LwCsjEuxopgkgpDy5v0pjGrvPPLS21Oqef8rDZZIfdYFU6SFLXUxii4gGpO7x0X3b8CpxZ;
   private Box m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO;
   private Box m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn;
   private double m$$f9hau5FGuH95fiDZzj83LyJR3KlcupmTOwkN6PrBUyHiLAnCdzeDg2C2jPgPFXHvrBeGj2ZqbwMuWTttIIeRkePoXEE5GB7aO;
   private double m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
   private double m$$f84wyPPLsjFldg1KFK1uGc6hZAjfmUjloZltbP465HJKDdIroC9CXHLkSVIf2wexb6I5y5mk6d8SG4tP1YrqAzvpeWZdlQFqC;
   private boolean m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK;
   private boolean m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw;
   private double m$$X6l2PladXVHF6jxYSTDjMDYjuFVc6WssUNHyKktDXH05sr1bo8wpRPrNNAm43HraBdRJnlxnnSKRQ3zfhrgUTi7388snpjeXk;
   private boolean m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM;
   private double m$$Kpa9NUBTlTcvgIyEZIDbzpkuSmQvfo0xG0lWYjEdCxBsirFtlQ6kYgGXKefMlqqcOTQp27mqS9q6F2Klmti46gmjyxyfdU4mD;
   private double m$$TKwF3JA7ud3W3hIoCTufySkqXWIUpVR6052lwhZP3Xc3FUDH7EFTJMPIVj9jRRUC9PrDIKzxDoLcZzKnPEF8Vm4cNyuepSN3x;
   private double m$$IAhpIoAgwnoNvv5u48ImTiUpc3ijHnyR4W7YPWb5iqR4t7U78j6zGlFhuCKahCNOSSxGgbHSs1SMV86erMZtjNi7LGAoGs6yP;
   private double m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW;
   private double m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt;
   private double m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy;
   private double m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4;
   private double m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12;
   private boolean m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1;
   private boolean m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK;
   private Vec3d m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ;
   private int m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
   private int m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i = 5;
   private int m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt;
   private int m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = Integer.MAX_VALUE;
   private float[] m$$wggg5lV2PBODRTNT8nQ5ZApjJDXCWvKEAxvSKv9Xpql89b7s4QT5i8nsQExpjY7cdZkTaWFYEIDjI3glXRPrFYRzeY7ILfpkz;
   private double m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
   private double m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
   private double m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
   private double m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS;
   private double m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT;
   private double m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk;
   private double m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR;
   private double m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC;
   private double m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK;
   private double m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd;
   private double m$$kzvOHGK7JhT6wYXROzIWc7gIFJsA3KMVX3UXPTLg0mIbr3rehTK2RsjgHGF1f2HsjllziKH2AxGq0t1Pow4x5TptD3HYjV5O7;
   private double m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY;
   private double m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p;
   private float m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
   private float m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
   private float m$$fGEKCvhsvU07RpWR9ctWjHttnNKNsFAW9jw1SkcFduWhev93O1HD8cBLGzyb5kfnL1HWNPPOW0lZa8GCKl2VveWG2qY8BaH6D;
   private float m$$OdogfFpicLKJR2KTArAxDSF0vk5G8vtbXP0Vk53Csaf5lP4gDgwugMPcahiN4tbf3WwLiTexd5vONxxc2MGdvxcr8gO3AhVKh;
   private int m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC;
   private int m$$xr8u1syNdYfzQPtJAcLX6EC38evcDPvI2VrLJYzSRDBGx8uhsjQHOUgBBhx3cqCr6XuVrvKMhLGB42CzPZELW5ERTRLWvPrGw;
   private int m$$jtPVytfahyabFpKKSkKaIUVCdqCXUbS2ywXVdn2lTPIXwZTY6NzzjyCFlTzRO5XxPK7pfIN7Q5UvWKWVXeIgO89HwDGAdEvFR;
   private int m$$RVdOuISEOqJNgRE4fcRqsuIGbbFC0MRSszyeipKyN8rUQXjbNXX8fba5clvCP6SY7Wn6yfvfw2aQ5YnO7j0Hex6rmiX7ehFyD;
   private float m$$KRnmfpRQUQtNiEsbgsqpcGVvaVUQUh0Kuy7avtUwjZgLhdNvn2MM5xHrEo5393MnvmdfsyxbUieWNQBrd8j6oEXGlB7afBKYO;
   private float m$$WwBvh9AOGU3DKKElqKsCIrtjlupYPoxMvDb70KOVYTa0nMmmmt0PvPr9lvkufF7qIxvPYznGNWwMT2ax0SDcQPaUCIlSonfzE;
   private boolean m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM;
   private boolean m$$aeU0kjA8kInrIN2aubOum8u7Bh8Gsesm8tFjKvacsVntlhLAteM3PT106btzpaaOn1eo43QREVRVVcio9CTExKmMclSW4XHa4;
   private boolean m$$kjmUbEiBQfpaVAIEb6N6ewFG3gcBVLBzj7IVRXnxOX9ypWWT5LSKaXezisXbYGF56XRhsAzzVax8lyk1ftUKVE8MhYJc287Cc;
   private double m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7;
   private boolean m$$I2V1CNeOpGWapfIfaLLTPJqALR4yHjrfQ9MDCqXGlbAjFF1euRooCBU4orMQ118lKjokgUKTEhljMFiDVBV5XylkPvw47EuLT;
   private boolean m$$faWfk2vonrfR1y65ej4zmMfaBzYpgdaTqzdX5mxnmW4ZXDG5fvKSSZeowinHqwisJkk7P9GZ74OtvL2jfaXOm9BrvNDJh3m5a;
   private static int protectionSeed = 1895885956;
   private static final long[] c;
   private static final Integer[] d;
   private static final long[] e;
   private static final Long[] f;
   private static final Object[] g;
   private static final String[] h;

   public void reset(int var1) {
      this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1 = this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK = false;
      this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ = null;
      this.m$$wggg5lV2PBODRTNT8nQ5ZApjJDXCWvKEAxvSKv9Xpql89b7s4QT5i8nsQExpjY7cdZkTaWFYEIDjI3glXRPrFYRzeY7ILfpkz = null;
      this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = 0;
      this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i = (int)(13606364L ^ var1 >>> 8);
      this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = (
            ((2113280560 ^ var1 + 31) + 18 >>> 18 | (2113280560 ^ var1 + 31) + 18 << 14) ^ protectionSeed
         )
         - 31;
      List var2 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
      var2.clear();
      Long2ObjectOpenHashMap var3 = this.m$$oYGi0W6INCBUE06x6lfHDQG5T8qsoucOCAmuKdvMlqNRO9CpgXl057RI0mpw7Qi8eHB1XEuP7DyaxOVeXv9oJTL16gBeVgCtJ;
      var3.clear();
   }

   public boolean isActive(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1
         && this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK;
   }

   public float[] m$$y6GwgjwYkeTktyJowY7EPKNEkGXxcKcOD39eLUasdmWLXPLapyVVu4usA0lHKcfKGiDnEQoA159jnI55tl3dTQuTYWCqKGzcE(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1
            && this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
         ? this.m$$wggg5lV2PBODRTNT8nQ5ZApjJDXCWvKEAxvSKv9Xpql89b7s4QT5i8nsQExpjY7cdZkTaWFYEIDjI3glXRPrFYRzeY7ILfpkz
         : null;
   }

   public int m$$gIQxzYnCyl2GBsGPB4NS7YtvHgdFH9ex8aEluumZXgYpf0nCTe4qllCmB1xHr1V8EcD9WfN1xacIfOIbWKEIZUujoQvbsDudA(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1
            && this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
         ? this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK
         : (((1041305770 ^ var1 + 31) + 17 >>> 17 | (1041305770 ^ var1 + 31) + 17 << 15) ^ protectionSeed) - 31;
   }

   public boolean m$$1xnYjbCTuhaCteOxUykDfoUg31ZMPHVIP8M0gLszSORuujvqOltav5rnrcGBIFzMmmoqVbUhczNVpNF8dkXweXqD232gall3l(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1
         && this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
         && this.m$$kjmUbEiBQfpaVAIEb6N6ewFG3gcBVLBzj7IVRXnxOX9ypWWT5LSKaXezisXbYGF56XRhsAzzVax8lyk1ftUKVE8MhYJc287Cc;
   }

   public List m$$TSG0w9WtImmSRxNm3ab6gxMgGNII1EOkuf0D4VQlRxRQ9K6HQpQn0RgtZgx0Hl8NpsvX16PD9Er92mfXCRVmWhAQqHmNgO9ht(int var1) {
      return this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1
            && this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
         ? this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH
         : List.of();
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Entity var1, double var2, boolean var4, double var5
   ) {
      this.m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM = false;
      this.m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK = var4;
      this.m$$X6l2PladXVHF6jxYSTDjMDYjuFVc6WssUNHyKktDXH05sr1bo8wpRPrNNAm43HraBdRJnlxnnSKRQ3zfhrgUTi7388snpjeXk = var5;
      double var9 = var2;
      Entity var8 = var1;
      MioType0707 var7 = this;
      var7.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var8, var9);
   }

   public void m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      Entity var1, double var2, double var4, double var6, double var8
   ) {
      this.m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM = true;
      this.m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK = false;
      long var10 = 9218868437227405312L;
      this.m$$X6l2PladXVHF6jxYSTDjMDYjuFVc6WssUNHyKktDXH05sr1bo8wpRPrNNAm43HraBdRJnlxnnSKRQ3zfhrgUTi7388snpjeXk = Double.POSITIVE_INFINITY;
      this.m$$Kpa9NUBTlTcvgIyEZIDbzpkuSmQvfo0xG0lWYjEdCxBsirFtlQ6kYgGXKefMlqqcOTQp27mqS9q6F2Klmti46gmjyxyfdU4mD = var4;
      this.m$$TKwF3JA7ud3W3hIoCTufySkqXWIUpVR6052lwhZP3Xc3FUDH7EFTJMPIVj9jRRUC9PrDIKzxDoLcZzKnPEF8Vm4cNyuepSN3x = var6;
      this.m$$IAhpIoAgwnoNvv5u48ImTiUpc3ijHnyR4W7YPWb5iqR4t7U78j6zGlFhuCKahCNOSSxGgbHSs1SMV86erMZtjNi7LGAoGs6yP = var8;
      double var14 = var2;
      Entity var13 = var1;
      MioType0707 var12 = this;
      var12.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var13, var14);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(Entity var1, double var2) {
      this.m$$T07LUbi1dw4XnboZVX4Ml0XdusdjehpeUyiyobHAxZR3AEH46qOEfZveLIU5Fk3NtRDWaqDLcUuy3nGYpJPNtyymqgcVRkjA1 = true;
      Long2ObjectOpenHashMap var10 = this.m$$oYGi0W6INCBUE06x6lfHDQG5T8qsoucOCAmuKdvMlqNRO9CpgXl057RI0mpw7Qi8eHB1XEuP7DyaxOVeXv9oJTL16gBeVgCtJ;
      var10.clear();
      ClientPlayerEntity var11 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$lEOvkK0dfpvVGQ8qWNG4oI44vd2LwCsjEuxopgkgpDy5v0pjGrvPPLS21Oqef8rDZZIfdYFU6SFLXUxii4gGpO7x0X3b8CpxZ = ShapeContext.of((Entity)var11);
      EntityPose var13 = EntityPose.GLIDING;
      ClientPlayerEntity var12 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      EntityDimensions var4 = ((LivingEntity)var12).getDimensions(var13);
      double var19 = 0.0;
      double var17 = 0.0;
      double var15 = 0.0;
      EntityDimensions var14 = var4;
      Box var10001 = var14.getBoxAt(var15, var17, var19);
      long var21 = 4591870180066957722L;
      double var24 = 0.1;
      Box var23 = var10001;
      this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO = var23.expand(var24);
      EntityDimensions var26 = var4;
      this.m$$f9hau5FGuH95fiDZzj83LyJR3KlcupmTOwkN6PrBUyHiLAnCdzeDg2C2jPgPFXHvrBeGj2ZqbwMuWTttIIeRkePoXEE5GB7aO = var26.eyeHeight();
      ClientPlayerEntity var27 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS = ((Entity)var27).getFinalGravity();
      Entity var28 = var1;
      this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn = var28.getBoundingBox();
      Entity var29 = var1;
      this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW = var29.getX();
      Entity var30 = var1;
      this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt = var30.getY();
      Entity var31 = var1;
      this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy = var31.getZ();
      this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW
         - var1.lastX;
      this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy
         - var1.lastZ;
      double var32 = this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4
            * this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4
         + this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12
            * this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12;
      double var5 = Math.sqrt(var32);
      long var34 = 4607182418800017408L;
      if (var5 > 1.0) {
         long var36 = 4607182418800017408L;
         this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4 *= 1.0 / var5;
         long var38 = 4607182418800017408L;
         this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12 *= 1.0 / var5;
      }

      boolean var10000;
      label85: {
         this.m$$f84wyPPLsjFldg1KFK1uGc6hZAjfmUjloZltbP465HJKDdIroC9CXHLkSVIf2wexb6I5y5mk6d8SG4tP1YrqAzvpeWZdlQFqC = var2;
         this.m$$RVdOuISEOqJNgRE4fcRqsuIGbbFC0MRSszyeipKyN8rUQXjbNXX8fba5clvCP6SY7Wn6yfvfw2aQ5YnO7j0Hex6rmiX7ehFyD = 0;
         List var40 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
         var40.clear();
         if (this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK) {
            List var44 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
            int var43 = this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
            Vec3d var42 = this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ;
            MioType0707 var41 = this;
            if (var41.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var42, var43, var44)) {
               var10000 = true;
               break label85;
            }
         }

         var10000 = false;
      }

      boolean var7;
      label80: {
         var7 = var10000;
         if (var7) {
            int var46 = 1871061041;
            MioType0707 var45 = this;
            if (var45.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR(var46)) {
               var10000 = true;
               break label80;
            }
         }

         var10000 = false;
      }

      boolean var8 = var10000;
      boolean var9 = var7;
      if (!var8
         && (
            this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ != null
               || !this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
         )) {
         var9 = false;
         Object var50 = null;
         byte var49 = 1;
         Object var48 = null;
         MioType0707 var47 = this;
         if (var47.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Vec3d)var48, var49, (List)var50)) {
            int var52 = 1871061041;
            MioType0707 var51 = this;
            if (var51.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR(var52)) {
               this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ = null;
               this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = 1;
               var8 = true;
               var7 = true;
               this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK = true;
               this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i = this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = 0;
            }
         }
      }

      if (var7
         ? !var8 && ++this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i >= 10
         : this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK
            || this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt != 0
            || ++this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i >= 5) {
         int var55 = -1118507474;
         boolean var54 = var7;
         MioType0707 var53 = this;
         var53.m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(var54, var55);
         var9 = false;
      }

      if (!var9) {
         label57: {
            List var56 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
            var56.clear();
            if (this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK) {
               List var60 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
               int var59 = this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
               Vec3d var58 = this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ;
               MioType0707 var57 = this;
               if (var57.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var58, var59, var60)) {
                  var10000 = true;
                  break label57;
               }
            }

            var10000 = false;
         }

         var9 = var10000;
      }

      if (var9) {
         this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = this.m$$xr8u1syNdYfzQPtJAcLX6EC38evcDPvI2VrLJYzSRDBGx8uhsjQHOUgBBhx3cqCr6XuVrvKMhLGB42CzPZELW5ERTRLWvPrGw;
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = this.m$$jtPVytfahyabFpKKSkKaIUVCdqCXUbS2ywXVdn2lTPIXwZTY6NzzjyCFlTzRO5XxPK7pfIN7Q5UvWKWVXeIgO89HwDGAdEvFR;
         this.m$$wggg5lV2PBODRTNT8nQ5ZApjJDXCWvKEAxvSKv9Xpql89b7s4QT5i8nsQExpjY7cdZkTaWFYEIDjI3glXRPrFYRzeY7ILfpkz = new float[]{
            this.m$$KRnmfpRQUQtNiEsbgsqpcGVvaVUQUh0Kuy7avtUwjZgLhdNvn2MM5xHrEo5393MnvmdfsyxbUieWNQBrd8j6oEXGlB7afBKYO,
            this.m$$WwBvh9AOGU3DKKElqKsCIrtjlupYPoxMvDb70KOVYTa0nMmmmt0PvPr9lvkufF7qIxvPYznGNWwMT2ax0SDcQPaUCIlSonfzE
         };
         this.m$$kjmUbEiBQfpaVAIEb6N6ewFG3gcBVLBzj7IVRXnxOX9ypWWT5LSKaXezisXbYGF56XRhsAzzVax8lyk1ftUKVE8MhYJc287Cc = this.m$$aeU0kjA8kInrIN2aubOum8u7Bh8Gsesm8tFjKvacsVntlhLAteM3PT106btzpaaOn1eo43QREVRVVcio9CTExKmMclSW4XHa4;
      } else {
         this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK = false;
         this.m$$wggg5lV2PBODRTNT8nQ5ZApjJDXCWvKEAxvSKv9Xpql89b7s4QT5i8nsQExpjY7cdZkTaWFYEIDjI3glXRPrFYRzeY7ILfpkz = null;
         this.m$$XYUYMcMt79GoSN39iI0RZhW5JAuSW75VDmnNPvx3nyVFxcSoxEYHQzuXpcK0WEeKI0jUsxpIz0Y5J6aEpcMUj9NGOjC9PmibK = Integer.MAX_VALUE;
         List var61 = this.m$$wJbni8Poq0mPxnDQBiz90Vh0v0e4rrwBhDTsswzAWR9Ou7ihEO0ybiMCy48LRjBsX3N1Cp0JmD0JBZwokh9LexVhEcxFglgWH;
         var61.clear();
      }
   }

   private boolean m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR(int var1) {
      return !this.m$$I2V1CNeOpGWapfIfaLLTPJqALR4yHjrfQ9MDCqXGlbAjFF1euRooCBU4orMQ118lKjokgUKTEhljMFiDVBV5XylkPvw47EuLT
         && !this.m$$faWfk2vonrfR1y65ej4zmMfaBzYpgdaTqzdX5mxnmW4ZXDG5fvKSSZeowinHqwisJkk7P9GZ74OtvL2jfaXOm9BrvNDJh3m5a
         && this.m$$jtPVytfahyabFpKKSkKaIUVCdqCXUbS2ywXVdn2lTPIXwZTY6NzzjyCFlTzRO5XxPK7pfIN7Q5UvWKWVXeIgO89HwDGAdEvFR
            != ((Integer.MAX_VALUE ^ protectionSeed & var1) - (protectionSeed ^ var1) ^ (protectionSeed | var1));
   }

   private void m$$fDJmDuLXjPwsZGbo5in30HHVgRdJRiWJIkpEwG00Ub9oVSqer9PPgV8Se717OEFGhEbN33HvG9QJlMDb0TRM6zs2tpT4yWjQ2(boolean var1, int var2) {
      this.m$$5w5EZqLQiAQe37pHZFEs1vJlLpdJ4diARSHth5KJraS4qMKr7jEZlMIF7ctB9WQjRGShP4TyX6JV6VHOsCxpQV7iJBhBuvm9i = 0;
      int var13 = (1395293161 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1006390768;
      MioType0707 var12 = this;
      var12.m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf(var13);
      boolean var3 = false;
      Vec3d var4 = null;
      int var5 = 0;
      double var6 = 0.0;
      if (var1) {
         Object var17 = null;
         int var16 = this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
         Vec3d var15 = this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ;
         MioType0707 var14 = this;
         if (var14.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var15, var16, (List)var17)) {
            var3 = true;
            var4 = this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ;
            var5 = this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU;
            long var18 = 4607182418800017408L;
            var6 = this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 + 1.0;
         }
      }

      Object var23 = null;
      byte var22 = 1;
      Object var21 = null;
      MioType0707 var20 = this;
      if (var20.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM((Vec3d)var21, var22, (List)var23)
         && (!var3 || this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 > var6)) {
         var3 = true;
         var4 = null;
         var5 = 1;
         var6 = this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7;
      }

      List var24 = this.m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy;
      int var8 = var24.size();
      int var9 = this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt;
      this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = 0;

      for (int var10 = 0; var10 < var8; var10++) {
         if (this.m$$RVdOuISEOqJNgRE4fcRqsuIGbbFC0MRSszyeipKyN8rUQXjbNXX8fba5clvCP6SY7Wn6yfvfw2aQ5YnO7j0Hex6rmiX7ehFyD
            >= (((1196786306 + (protectionSeed ^ var2) ^ 19) >>> 10 | (1196786306 + (protectionSeed ^ var2) ^ 19) << 22) - (var2 << 12) ^ 14811609)) {
            this.m$$QM7xWCty71WUazmd81aPW8fD5uXIReXVEHJNcfxasWXrTgshfRKafBAqDL4retshMhFsGJmBREZ4kkbUv94OqDc07OgaizmFt = (var9 + var10) % var8;
            break;
         }

         int var26 = (var9 + var10) % var8;
         List var25 = this.m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy;
         Vec3d var11 = (Vec3d)var25.get(var26);
         double var10001 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW + var11.x;
         double var10002 = this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt + var11.y;
         double var10003 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy + var11.z;
         int var34 = (137630942 + (var2 & 3) ^ 0) - (var2 & 65536) ^ 16777216;
         double var32 = var10003;
         double var30 = var10002;
         double var28 = var10001;
         MioType0707 var27 = this;
         if (var27.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var28, var30, var32, var34)) {
            var10001 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW + var11.x;
            var10002 = this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt
               + var11.y
               + this.m$$f9hau5FGuH95fiDZzj83LyJR3KlcupmTOwkN6PrBUyHiLAnCdzeDg2C2jPgPFXHvrBeGj2ZqbwMuWTttIIeRkePoXEE5GB7aO;
            var10003 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy + var11.z;
            Box var35 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn;
            Vec3d var43 = var35.getCenter();
            double var41 = var10003;
            double var39 = var10002;
            double var37 = var10001;
            MioType0707 var36 = this;
            if (var36.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var37, var39, var41, var43)) {
               Object var47 = null;
               byte var46 = 0;
               Vec3d var45 = var11;
               MioType0707 var44 = this;
               if (var44.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var45, var46, (List)var47)
                  && (!var3 || this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 > var6)) {
                  var3 = true;
                  var4 = var11;
                  var5 = 0;
                  var6 = this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7;
                  int var49 = (-467448060 + (~var2 & protectionSeed) ^ var2 >>> 3) - -1006390768;
                  MioType0707 var48 = this;
                  if (var48.m$$7Yw5jvzjH2E5mIe6lSm8srA3TgJSgkizc2RSw4Jy47pK4mu3o5YfgeM10bfVh8AzKQON7amuqRvjLcVCw4p5ggTRYokJhOkhR(var49)) {
                     break;
                  }
               }
            }
         }
      }

      this.m$$HFcNvgmTYuWZFMeFnnisMPYzXErkSHcgtn4fJGqeBi1xgtVd2BVwqreoGOiC0dWgLLYwLXNpBqKwoGlEKbKcTWx7exAx3lqLK = var3;
      if (var3
         && (
            var4 != this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ
               || var5 != this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU
         )) {
         this.m$$eJ4vpRJuDz0xw6SHwBMN5bA1F4flBSo620mRAx7gemUgqmns1hezTo2badie7tfd31dcdqG3zzER9svz7QWQp4SkRty3klvMQ = var4;
         this.m$$ewqFFF9AZgnD5MisUHMxei3Gr21h4oTYrdxVGkBeaXMR5vkA9Ea7AeuoAdSRiddWMONJnAa4Joj20BNmeQzfpRib5N2ID9GEU = var5;
      }
   }

   private void m$$YtDx6lT1CtuEZ5sSFBAjWneiJlxZFGQIyyR00zypSgWMcVxldXP6vFZuPE7iTF6q7mcRTJ8J79lhNkO5L6CoJH5lMtfneMKHf(int var1) {
      List var22 = this.m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy;
      var22.clear();

      for (double var5 : m$$pzNZXwgOONYB4Y1PUXxO2VhqapvRVeqDciERdZoMVZHUEH0OkulIrEehcMo9ub2wXsVVCnEMwd0JlMR4Bo9SX4CZv8utmMmza) {
         List var10000 = this.m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy;
         Vec3d var24 = new Vec3d(0.0, var5, 0.0);
         List var23 = var10000;
         var23.add(var24);
      }

      ClientPlayerEntity var25 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var50 = ((Entity)var25).getZ() - this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy;
      ClientPlayerEntity var26 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
      double var29 = ((Entity)var26).getX() - this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW;
      double var27 = var50;
      double var47 = MathHelper.atan2(var27, var29);

      for (int var48 = 0; var48 < (-1333543689 - (protectionSeed & ~var1) ^ ~var1) - (protectionSeed & var1); var48++) {
         int var51 = var48 + 1;
         int var31 = -1564749780;
         int var10001 = (Integer.reverseBytes(var31) ^ var1 - 37) + 43 << 16;
         int var32 = -1564749780;
         int var33 = (var10001 | (Integer.reverseBytes(var32) ^ var1 - 37) + 43 >>> 16) ^ 1895885997;
         int var52 = var51 / (Integer.reverse(var33) - 37);
         int var34 = -1564749780;
         int var10002 = (Integer.reverseBytes(var34) ^ var1 - 37) + 43 << 16;
         int var35 = -1564749780;
         int var36 = (var10002 | (Integer.reverseBytes(var35) ^ var1 - 37) + 43 >>> 16) ^ 1895885997;
         int var49 = var52 * (var48 % (Integer.reverse(var36) - 37) == 1 ? 1 : -1);
         double var54 = var49 * MioType0353.m$$g1oQ6qW4rOlsdwRBWQZv40tLElD3TLhwJArP9XtfzcwMgeQNEPLuBJwJR5RMURbqsAJ9EOm19L2Nz06hx710EXBoA3Jco4J1q;
         long var37 = 4611686018427387904L;
         double var55 = var54 * 2.0;
         long var39 = 4625196817309499392L;
         double var6 = var47 + var55 / 16.0;
         double var41 = var6;
         double var8 = Math.cos(var41);
         double var43 = var6;
         double var10 = Math.sin(var43);

         for (double var15 : m$$ukpEOwMdG8SUWZiccQAPqa2FRTDVS8gF27Y13cpyLdJVAru20Skt5aT9vwcPvzc6ikpNBcoI9ErAULyHv9e1b2t69XN9keWQ2) {
            for (double var20 : m$$W55TWi4zI0PBRolN4dNNcUqiKWJC6fRHm24xgcEqPRS7M41bXpSop7hoB3LwR69QaNA5L7hATGBJVRxf9vyHiFrZR1jgFXu8L) {
               List var53 = this.m$$0vjr8QyXxCzmhCRgBxIcR73ofMnlmPYlhH8upPomwzLehgLJOseTyTuGMLP5bfy1hkuCVuZnHiONK93P2iFLwYWDXVaqIHnWy;
               Vec3d var46 = new Vec3d(var8 * var15, var20, var10 * var15);
               List var45 = var53;
               var45.add(var46);
            }
         }
      }
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(Vec3d var1, int var2, List var3) {
      boolean var10001;
      label122: {
         int var31 = -178839889;
         MioType1463 var30 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         Vec3d var4 = var30.m$$Fn9BWUSZeJIULtr5PyLlTFNc09CuFgxM5JnFVCjU061YghwGpqr7P1ZQU1UAU88zxc7nodcRYQauwb9cI4p82IHVxstc0fw64(var31);
         ClientPlayerEntity var32 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8 = ((Entity)var32).getX();
         ClientPlayerEntity var33 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = ((Entity)var33).getY();
         ClientPlayerEntity var34 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.player;
         this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK = ((Entity)var34).getZ();
         this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS = var4.x;
         this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT = var4.y;
         this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk = var4.z;
         int var35 = -414119848;
         this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p = MioType0342.m$$M8uo5mLHeuEu63degkLaMfFriBAMicu7VgCbufiv3tYJjKCuFVOd6JE14x8cO9Zd8f501yJjUKlM0rWEulL9y0kcvGRUBfZzJ(
            var35
         );
         this.m$$I2V1CNeOpGWapfIfaLLTPJqALR4yHjrfQ9MDCqXGlbAjFF1euRooCBU4orMQ118lKjokgUKTEhljMFiDVBV5XylkPvw47EuLT = this.m$$faWfk2vonrfR1y65ej4zmMfaBzYpgdaTqzdX5mxnmW4ZXDG5fvKSSZeowinHqwisJkk7P9GZ74OtvL2jfaXOm9BrvNDJh3m5a = this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw = false;
         int var37 = 1860216632;
         MioType1463 var36 = MioClient.m$$C90DhUSfEvs5qHzNLPNmsCkye88E4rJecGr7UkMvUBW3mQ6Cc3moMWMfdjcjyBuiJyuRGYwr9kVLRKtTfGWNiAsWhz0NFPijP;
         float[] var5 = var36.m$$dE5BHvL2JPLXbt27CdDYs2KHSfG6rWeLAWdSp0aQMFaVPsz06a5T1eT3QtcFb6CoQaalAfxcQ3yR1poOmyrp1HkKJcc0bf33q(var37);
         this.m$$fGEKCvhsvU07RpWR9ctWjHttnNKNsFAW9jw1SkcFduWhev93O1HD8cBLGzyb5kfnL1HWNPPOW0lZa8GCKl2VveWG2qY8BaH6D = var5[0];
         this.m$$OdogfFpicLKJR2KTArAxDSF0vk5G8vtbXP0Vk53Csaf5lP4gDgwugMPcahiN4tbf3WwLiTexd5vONxxc2MGdvxcr8gO3AhVKh = var5[1];
         if (this.m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM) {
            double var10002 = -this.m$$IAhpIoAgwnoNvv5u48ImTiUpc3ijHnyR4W7YPWb5iqR4t7U78j6zGlFhuCKahCNOSSxGgbHSs1SMV86erMZtjNi7LGAoGs6yP;
            long var38 = 4576918229304087675L;
            if (this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT < var10002 - 0.01) {
               var10001 = true;
               break label122;
            }
         }

         var10001 = false;
      }

      this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM = (boolean)var10001;
      this.m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC = var1 == null ? 1 : var2;
      double var6 = var1 == null
         ? this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW
         : this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW + var1.x;
      double var8 = var1 == null
         ? this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt
         : this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt + var1.y;
      double var10 = var1 == null
         ? this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy
         : this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy + var1.z;
      int var48 = 712990664;
      byte var47 = 0;
      double var45 = this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
      double var43 = this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
      double var41 = this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
      MioType0707 var40 = this;
      if (var40.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var41, var43, var45, var47, var48)) {
         double var181 = this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt
            + MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
         byte var56 = 0;
         double var54 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy;
         double var52 = var181;
         double var50 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW;
         MioType0707 var49 = this;
         var49.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var50, var52, var54, var56);
         this.m$$xr8u1syNdYfzQPtJAcLX6EC38evcDPvI2VrLJYzSRDBGx8uhsjQHOUgBBhx3cqCr6XuVrvKMhLGB42CzPZELW5ERTRLWvPrGw = 1;
         this.m$$KRnmfpRQUQtNiEsbgsqpcGVvaVUQUh0Kuy7avtUwjZgLhdNvn2MM5xHrEo5393MnvmdfsyxbUieWNQBrd8j6oEXGlB7afBKYO = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
         this.m$$WwBvh9AOGU3DKKElqKsCIrtjlupYPoxMvDb70KOVYTa0nMmmmt0PvPr9lvkufF7qIxvPYznGNWwMT2ax0SDcQPaUCIlSonfzE = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
         this.m$$aeU0kjA8kInrIN2aubOum8u7Bh8Gsesm8tFjKvacsVntlhLAteM3PT106btzpaaOn1eo43QREVRVVcio9CTExKmMclSW4XHa4 = this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM;
         int var59 = -1921336607;
         byte var58 = 0;
         MioType0707 var57 = this;
         return var57.m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(var58, var59);
      }

      for (int var12 = 0; var12 < 80; var12++) {
         double var13;
         double var15;
         label114: {
            this.m$$RVdOuISEOqJNgRE4fcRqsuIGbbFC0MRSszyeipKyN8rUQXjbNXX8fba5clvCP6SY7Wn6yfvfw2aQ5YnO7j0Hex6rmiX7ehFyD++;
            var13 = this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4 * var12;
            var15 = this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12 * var12;
            if (this.m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK) {
               double var178 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW + var13;
               double var10004 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy + var15;
               int var67 = -721205821;
               double var65 = var10004;
               double var63 = this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt;
               double var61 = var178;
               MioType0707 var60 = this;
               if (var60.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(var61, var63, var65, var67)
                  > this.m$$X6l2PladXVHF6jxYSTDjMDYjuFVc6WssUNHyKktDXH05sr1bo8wpRPrNNAm43HraBdRJnlxnnSKRQ3zfhrgUTi7388snpjeXk
                     * this.m$$X6l2PladXVHF6jxYSTDjMDYjuFVc6WssUNHyKktDXH05sr1bo8wpRPrNNAm43HraBdRJnlxnnSKRQ3zfhrgUTi7388snpjeXk) {
                  var10001 = true;
                  break label114;
               }
            }

            var10001 = false;
         }

         this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw = var10001;
         label109:
         if (this.m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC == 0) {
            if (!(this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n < var8)) {
               double var170 = var6 + var13;
               double var10003 = var10 + var15;
               int var75 = -721205821;
               double var73 = var10003;
               double var71 = var8;
               double var69 = var170;
               MioType0707 var68 = this;
               double var10000 = var68.m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
                  var69, var71, var73, var75
               );
               long var76 = 4621256167635550208L;
               if (!(var10000 <= 9.0)) {
                  break label109;
               }
            }

            this.m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC = 1;
         }

         if (this.m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC == 0) {
            double var171 = var6 + var13;
            double var182 = var10 + var15;
            int var85 = var12;
            double var83 = var182;
            double var81 = var8;
            double var79 = var171;
            MioType0707 var78 = this;
            var78.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var79, var81, var83, var85);
         } else {
            double var172 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW + var13;
            double var179 = this.m$$GrwIMc8iGVpQofQiLq9HYejbQ7V8hW9maUhyiGfE2gS9PcM5j0IjgkzCYrAepuhgaVPVMQhPBI7IfPgeGZTIKXnw898I7LVgt
               + MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
            double var183 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy + var15;
            int var93 = var12;
            double var91 = var183;
            double var89 = var179;
            double var87 = var172;
            MioType0707 var86 = this;
            var86.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var87, var89, var91, var93);
         }

         if (var12 == 0) {
            this.m$$xr8u1syNdYfzQPtJAcLX6EC38evcDPvI2VrLJYzSRDBGx8uhsjQHOUgBBhx3cqCr6XuVrvKMhLGB42CzPZELW5ERTRLWvPrGw = this.m$$9AoiVxTLxwfPFhY2sXbD1yJuMMLN4XqdLwGoxK6XbSNOFApfTehXY2OYFLGWJQyu4ZJK9zCim3SEQC5SescgVeJ2auBbupRgC;
            this.m$$KRnmfpRQUQtNiEsbgsqpcGVvaVUQUh0Kuy7avtUwjZgLhdNvn2MM5xHrEo5393MnvmdfsyxbUieWNQBrd8j6oEXGlB7afBKYO = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            this.m$$WwBvh9AOGU3DKKElqKsCIrtjlupYPoxMvDb70KOVYTa0nMmmmt0PvPr9lvkufF7qIxvPYznGNWwMT2ax0SDcQPaUCIlSonfzE = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
            this.m$$aeU0kjA8kInrIN2aubOum8u7Bh8Gsesm8tFjKvacsVntlhLAteM3PT106btzpaaOn1eo43QREVRVVcio9CTExKmMclSW4XHa4 = this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM;
         }

         if (this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT
            > m$$DEHJHDzjT3norlSJ42g2EHL4dgW3iXjKUwnoD1ewsAhoFVg1kwXp0yUUFdqTTsuEBugMnhLneERixDJNLRQfYJkmVekCHo3rC) {
            long var94 = 4607182418800017408L;
            if (this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p > 1.0) {
               long var96 = 4607182418800017408L;
               this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p = 1.0;
               this.m$$I2V1CNeOpGWapfIfaLLTPJqALR4yHjrfQ9MDCqXGlbAjFF1euRooCBU4orMQ118lKjokgUKTEhljMFiDVBV5XylkPvw47EuLT = true;
            }
         }

         double var17 = this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
         double var19 = this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
         double var21 = this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
         double var23 = this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS;
         double var25 = this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT;
         double var27 = this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk;
         if (!this.m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM) {
            int var105 = -1840333471;
            double var103 = this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk;
            double var101 = this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT;
            double var99 = this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS;
            MioType0707 var98 = this;
            var98.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var99, var101, var103, var105);
         }

         if (this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw) {
            float var168 = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
            float var173 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
            float var180 = this.m$$fGEKCvhsvU07RpWR9ctWjHttnNKNsFAW9jw1SkcFduWhev93O1HD8cBLGzyb5kfnL1HWNPPOW0lZa8GCKl2VveWG2qY8BaH6D;
            float var184 = this.m$$OdogfFpicLKJR2KTArAxDSF0vk5G8vtbXP0Vk53Csaf5lP4gDgwugMPcahiN4tbf3WwLiTexd5vONxxc2MGdvxcr8gO3AhVKh;
            Vec3d var110 = new Vec3d(
               this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR,
               this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC,
               this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK
            );
            float var109 = var184;
            float var108 = var180;
            float var107 = var173;
            float var106 = var168;
            Vec3d var29 = FireworksModule.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var106, var107, var108, var109, var110
            );
            this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR = this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR
               + var29.x;
            this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC = this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC
               + var29.y;
            this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK
               + var29.z;
         }

         this.m$$fGEKCvhsvU07RpWR9ctWjHttnNKNsFAW9jw1SkcFduWhev93O1HD8cBLGzyb5kfnL1HWNPPOW0lZa8GCKl2VveWG2qY8BaH6D = this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q;
         this.m$$OdogfFpicLKJR2KTArAxDSF0vk5G8vtbXP0Vk53Csaf5lP4gDgwugMPcahiN4tbf3WwLiTexd5vONxxc2MGdvxcr8gO3AhVKh = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
         double var122 = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK;
         double var120 = this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC;
         double var118 = this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR;
         double var116 = this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
         double var114 = this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
         double var112 = this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
         MioType0707 var111 = this;
         if (!var111.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var112, var114, var116, var118, var120, var122
         )) {
            return false;
         }

         this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8 = this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8
            + this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR;
         this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n = this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n
            + this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC;
         this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK = this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK
            + this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK;
         if (this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC < 0.0) {
            this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p = this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p
               - this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC;
         }

         if (this.m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK
            && !this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw) {
            long var124 = 4591870180066957722L;
            double var174 = this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR
               + this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd * 0.1;
            long var126 = 4609434218613702656L;
            this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS = var174
               + (
                     this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd * 1.5
                        - this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR
                  )
                  * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            long var128 = 4591870180066957722L;
            double var175 = this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC
               + this.m$$kzvOHGK7JhT6wYXROzIWc7gIFJsA3KMVX3UXPTLg0mIbr3rehTK2RsjgHGF1f2HsjllziKH2AxGq0t1Pow4x5TptD3HYjV5O7 * 0.1;
            long var130 = 4609434218613702656L;
            this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT = var175
               + (
                     this.m$$kzvOHGK7JhT6wYXROzIWc7gIFJsA3KMVX3UXPTLg0mIbr3rehTK2RsjgHGF1f2HsjllziKH2AxGq0t1Pow4x5TptD3HYjV5O7 * 1.5
                        - this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC
                  )
                  * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
            long var132 = 4591870180066957722L;
            double var176 = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK
               + this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY * 0.1;
            long var134 = 4609434218613702656L;
            this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk = var176
               + (
                     this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY * 1.5
                        - this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK
                  )
                  * MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         } else {
            this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS = this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR;
            this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT = this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC;
            this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK;
         }

         if (var3 != null) {
            Vec3d var137 = new Vec3d(
               this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8,
               this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n,
               this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK
            );
            List var136 = var3;
            var136.add(var137);
         }

         int var185 = var12 + 1;
         int var146 = 712990664;
         int var145 = var185;
         double var143 = this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
         double var141 = this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
         double var139 = this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
         MioType0707 var138 = this;
         if (var138.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var139, var141, var143, var145, var146)
            )
          {
            int var10001IntegerPart = var12 + 1;
            int var149 = -1921336607;
            int var148 = var10001IntegerPart;
            MioType0707 var147 = this;
            var147.m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(var148, var149);
            int var163 = var12;
            double var161 = var27;
            double var159 = var25;
            double var157 = var23;
            double var155 = var21;
            double var153 = var19;
            double var151 = var17;
            MioType0707 var150 = this;
            if (!var150.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
               var151, var153, var155, var157, var159, var161, var163
            )) {
               long var164 = 4621819117588971520L;
               this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 -= 10.0;
               this.m$$faWfk2vonrfR1y65ej4zmMfaBzYpgdaTqzdX5mxnmW4ZXDG5fvKSSZeowinHqwisJkk7P9GZ74OtvL2jfaXOm9BrvNDJh3m5a = true;
            }

            return true;
         }
      }

      this.m$$jtPVytfahyabFpKKSkKaIUVCdqCXUbS2ywXVdn2lTPIXwZTY6NzzjyCFlTzRO5XxPK7pfIN7Q5UvWKWVXeIgO89HwDGAdEvFR = Integer.MAX_VALUE;
      long var166 = 4636737291354636288L;
      this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 = this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p
         - 100.0;
      return true;
   }

   private boolean m$$GqXNTmOMxryUax87jqv1B4srsK4XOZhzdlKzFtUTXjkJ8fsWrHPsnzdC7VkNMVbCzyPxMfJhMNnRSHBp8qhMq2wVOvHEHuTWH(int var1, int var2) {
      this.m$$jtPVytfahyabFpKKSkKaIUVCdqCXUbS2ywXVdn2lTPIXwZTY6NzzjyCFlTzRO5XxPK7pfIN7Q5UvWKWVXeIgO89HwDGAdEvFR = var1;
      long var3 = 4594572339843380019L;
      this.m$$9WL0ClXcfda6ZY5AhRipvVNlNkoA4ZHz97xEgVkvJBDM1Hl0Y1SmkIonXT5ZUmeHPsyOmJXiiGSvMZdTVy48dGHejXQPTZxF7 = this.m$$Nq7CqCnkWs2bMLLszCdZ8e8eP5HvKzQXjatukrrLT9to2zgMI1FNMTLiUY8gWGJDlJhFcYtjQnbghuwzWJOmbAomGpE31Ch9p
         - 0.15 * var1;
      return true;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var1, double var3, double var5, double var7, double var9, double var11, int var13
   ) {
      for (int var14 = 0; var14 < 6; var14++) {
         int var10004 = var13 + var14;
         int var23 = 712990664;
         int var22 = var10004;
         double var20 = var5;
         double var18 = var3;
         double var16 = var1;
         MioType0707 var15 = this;
         if (var15.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var16, var18, var20, var22, var23)) {
            return true;
         }

         double var35 = var11;
         double var33 = var9;
         double var31 = var7;
         double var29 = var5;
         double var27 = var3;
         double var25 = var1;
         MioType0707 var24 = this;
         if (!var24.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
            var25, var27, var29, var31, var33, var35
         )) {
            return false;
         }

         var1 += var7;
         var3 += var9;
         var5 += var11;
         long var37 = 4606371771103313920L;
         var7 *= 0.91F;
         double var10000 = var9 - this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS;
         long var39 = 4607002274986721280L;
         var9 = var10000 * 0.98F;
         long var41 = 4606371771103313920L;
         var11 *= 0.91F;
      }

      return false;
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      double var1, double var3, double var5, int var7
   ) {
      if (this.m$$jZ1mT19ciRVpHkMowCSxO0kF6iplqhVOTFCdJAegje1XJifd3zKxLtSG5uSryPLY9oyiMHEi6K57J2Sii06n4eelMrzDPCvFM) {
         int var16 = -2070170517;
         int var15 = var7;
         double var13 = var5;
         double var11 = var3;
         double var9 = var1;
         MioType0707 var8 = this;
         var8.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var9, var11, var13, var15, var16);
      } else {
         int var24 = -1820576971;
         double var22 = var5;
         double var20 = var3;
         double var18 = var1;
         MioType0707 var17 = this;
         var17.m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(var18, var20, var22, var24);
      }
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      double var1, double var3, double var5, int var7, int var8
   ) {
      double var9 = var1 - this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
      double var11 = var3 - this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
      double var13 = var5 - this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
      double var23 = var9 * var9 + var13 * var13;
      double var15 = Math.sqrt(var23);
      boolean var32 = true;
      double var30 = var13;
      double var28 = var11;
      double var26 = var9;
      MioType0707 var25 = this;
      var25.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var26, var28, var30, var32);
      double var17 = this.m$$44bA7VsqlO5dvHk4PKeYoKOqBQIq0d9SE16UYTf4Z0KqUxWDd4ERlhnk2L9aDVRmbMgE9zwWZ5Ct5P1wDdr54DwCXJ7g59SZW
         + this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4 * var7
         - this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
      double var19 = this.m$$u4yfZiHTvCHgwCC4Fzdn6xugx9Khe8JGK30OII18jNrBFw0AivFFIciJHsupi9c6UF5D3FtzxzmkBBV6wFJaz8lrNiX9mRfiy
         + this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12 * var7
         - this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
      double var10000 = this.m$$Kpa9NUBTlTcvgIyEZIDbzpkuSmQvfo0xG0lWYjEdCxBsirFtlQ6kYgGXKefMlqqcOTQp27mqS9q6F2Klmti46gmjyxyfdU4mD;
      double var33 = var17 * var17 + var19 * var19;
      double var10001 = Math.sqrt(var33);
      long var35 = 4607182418800017408L;
      double var39 = 1.0;
      double var37 = var10001;
      double var43 = Math.min(var37, var39);
      double var41 = var10000;
      double var21 = Math.min(var41, var43);
      this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM = var11 < 0.0
         && this.m$$TKwF3JA7ud3W3hIoCTufySkqXWIUpVR6052lwhZP3Xc3FUDH7EFTJMPIVj9jRRUC9PrDIKzxDoLcZzKnPEF8Vm4cNyuepSN3x > 0.0
         && (
            this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM
               || var15 <= -var11 / this.m$$TKwF3JA7ud3W3hIoCTufySkqXWIUpVR6052lwhZP3Xc3FUDH7EFTJMPIVj9jRRUC9PrDIKzxDoLcZzKnPEF8Vm4cNyuepSN3x * var21
         );
      long var45 = 4547007122018943789L;
      if (var15 < 1.0E-4) {
         this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK = 0.0;
      } else {
         this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR = var9 / var15 * var21;
         this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK = var13 / var15 * var21;
      }

      this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC = this.m$$gMd2fjvAg35ehFFNr6Pv1z36wfWJeb5HWU8qt47lCeGwcoGnMXIFchja1Z8sVcUyXFuMXuJmfBz9zqbTeLJ51hHyLQ4KUUYqM
         ? -this.m$$TKwF3JA7ud3W3hIoCTufySkqXWIUpVR6052lwhZP3Xc3FUDH7EFTJMPIVj9jRRUC9PrDIKzxDoLcZzKnPEF8Vm4cNyuepSN3x
         : -this.m$$IAhpIoAgwnoNvv5u48ImTiUpc3ijHnyR4W7YPWb5iqR4t7U78j6zGlFhuCKahCNOSSxGgbHSs1SMV86erMZtjNi7LGAoGs6yP;
   }

   private void m$$x5QH4L3hney9qeQgTrjWOydJNKwKCPJIgUy8PINHDpj1YL0R7QyRitEZa2YqMS9JT38l0imt4vrm22DlObTy9nATU1jse4DGs(
      double var1, double var3, double var5, int var7
   ) {
      double var8 = var1 - this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
      double var10 = var3 - this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
      double var12 = var5 - this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
      double var45 = var8 * var8 + var10 * var10 + var12 * var12;
      double var14 = Math.sqrt(var45);
      long var47 = 4547007122018943789L;
      if (var14 < 1.0E-4) {
         var12 = 0.0;
         var8 = 0.0;
         long var49 = -4616189618054758400L;
         var10 = -1.0;
      } else {
         var8 /= var14;
         var10 /= var14;
         var12 /= var14;
      }

      double var16 = var8;
      double var18 = var10;
      double var20 = var12;
      if (this.m$$ayUI0igYddzNwBJtY24oaxfKR5vBPxqCGKPJG0Oo8rurNYOyF93fjfwjbPXjKKeEebuZGw8Y1SMmD5EgX9mrIFYy9YubMe2HK) {
         double var10000;
         if (this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw) {
            long var51 = 4607182418800017408L;
            var10000 = 1.0;
         } else {
            var10000 = MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
         }

         double var22 = var10000;
         if (this.m$$YMmM2qikcnxvrl5LtSvIwyugqjUUzxHQyQxkXtnIgeJ4YHZuJNDBhAHsmatF1ZZlBRanGc7ZnipxTayR5ifDUnjyVyJqO73mw) {
            long var53 = 4605380978949069210L;
            var10000 = 0.8;
         } else {
            long var55 = 4605831338911806259L;
            var10000 = 0.85;
         }

         double var24 = var10000;

         for (int var26 = 0; var26 < ((73304294 + var7 >>> 15 | 73304294 + var7 << 17) ^ var7 >>> 4) - protectionSeed; var26++) {
            boolean var64 = false;
            double var62 = var20;
            double var60 = var18;
            double var58 = var16;
            MioType0707 var57 = this;
            var57.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var58, var60, var62, var64);
            double var10001 = this.m$$a7YbI0HM5cDJwWpeTnaUlC2Ru6Zf3ejFeT1wxh5V1zrkgHCBpzUwt0PELMmEc1ZAXsnjUh6hDxXANNB8jbbAk9cIRupfmmJeS;
            double var10002 = this.m$$VMEnEgjhCZTsJdLHpMVc2GAcSntogXAmdZ27dUjgSqLIzou9iW1XoMDuFfbMmOuDcu3sC6vYIw58k9TnPSSVRicCHq4QTzVOT;
            double var10003 = this.m$$ClM9BrWIFlxwNFDnLcPyWA7WIjBlz8biDCdENX9vIsiIF6vgK1oiDrR9oB0ilb1GdDJO5Y6sCSEyYPHOn9yH2WIArzp5PaEBk;
            int var65 = ((1319284496 + (protectionSeed - var7) >>> 6 | 1319284496 + (protectionSeed - var7) << 26) ^ protectionSeed + var7) - var7;
            int var73 = Integer.reverseBytes(var65) ^ protectionSeed;
            double var71 = var10003;
            double var69 = var10002;
            double var67 = var10001;
            MioType0707 var66 = this;
            var66.m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(var67, var69, var71, var73);
            double var27 = this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR * var22;
            double var29 = this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC * var22;
            double var31 = this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK * var22;
            double var33 = var27 * var8 + var29 * var10 + var31 * var12;
            double var35 = var27 - var8 * var33;
            double var37 = var29 - var10 * var33;
            double var39 = var31 - var12 * var33;
            double var74 = var35 * var35 + var37 * var37 + var39 * var39;
            double var41 = Math.sqrt(var74);
            if (var41 >= var24) {
               var16 = -var35;
               var18 = -var37;
               var20 = -var39;
            } else {
               long var76 = 4607182418800017408L;
               double var78 = 1.0 - var41 * var41 / (var24 * var24);
               double var43 = Math.sqrt(var78);
               var16 = var8 * var43 - var35 / var24;
               var18 = var10 * var43 - var37 / var24;
               var20 = var12 * var43 - var39 / var24;
            }
         }
      }

      boolean var87 = true;
      double var85 = var20;
      double var83 = var18;
      double var81 = var16;
      MioType0707 var80 = this;
      var80.m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(var81, var83, var85, var87);
   }

   private void m$$ryotDPMzJPrUNV25QRwaVyQdwIWgbdTJv4dBiABXsh3YpcgFgltvJhmq5rNt53u2tP2WpEps2GLsbtmefBLaU2MY57esefyEZ(
      double var1, double var3, double var5, boolean var7
   ) {
      double var13 = var1;
      double var11 = var5;
      float var15 = (float)(
            MathHelper.atan2(var11, var13) * MioType0570.m$$ntd1j0pJgku4DNqV6rtZC07It5Rwq2Xca3QKwaUhn1iiuFrMyEXHjB86irX8HHVYX6TtAK0Phj69B57ormsgmFw3uD9OANKza
         )
         - MioType1647.m$$oYWvQZsEbpfDoTm4D0DoEIyWHeWi1TwkifHZ4VqXEdcdajalrFoLjDaoZPxmxe8hBVWwcpg7Gztpbos1dHWlS5pF19S3dmwjl;
      this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q = MathHelper.wrapDegrees(var15);
      double var10001 = -var3;
      double var16 = var1 * var1 + var5 * var5;
      double var20 = Math.sqrt(var16);
      double var18 = var10001;
      this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = (float)(
         MathHelper.atan2(var18, var20) * MioType0570.m$$ntd1j0pJgku4DNqV6rtZC07It5Rwq2Xca3QKwaUhn1iiuFrMyEXHjB86irX8HHVYX6TtAK0Phj69B57ormsgmFw3uD9OANKza
      );
      if (var7) {
         float var23 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB;
         float var22 = 0.0F;
         this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB = Math.max(var22, var23);
      }

      float var8 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB
         * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      float var9 = -this.m$$luaKuZRZq39NTdMDk9KwocWDe8Te7GOuDMC1X9RFzkumAeYkvD8DpQcQvnj2TF1menYPBgRhI6c9ZErt5boIx7PCx65hxvI6Q
         * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var24 = var8;
      float var10 = MathHelper.cos(var24);
      double var26 = var9;
      this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd = MathHelper.sin(var26) * var10;
      double var28 = var8;
      this.m$$kzvOHGK7JhT6wYXROzIWc7gIFJsA3KMVX3UXPTLg0mIbr3rehTK2RsjgHGF1f2HsjllziKH2AxGq0t1Pow4x5TptD3HYjV5O7 = -MathHelper.sin(var28);
      double var30 = var9;
      this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY = MathHelper.cos(var30) * var10;
   }

   private void m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      double var1, double var3, double var5, int var7
   ) {
      float var8 = this.m$$JPlxxuOn7PUULs4dBLuHcLaaWUiyhgiRsB6RV8oZsTcjpgDcPJOu6T9IvH2Ngvdp56loW7veqQzSgi7jJ5KYJJKLAuy8Ps3JB
         * MioType0239.m$$z0scFQClLtZ79qZC8oGE3g1m3Ej1b1NxJFbCoV6dUF0Lh392gEJdsOh86IceN82H8XrYtTBHzsxJBKFgB6ByJ9GvNsl0bsjSW;
      double var19 = var8;
      double var9 = Math.cos(var19);
      double var11 = var9 * var9;
      double var21 = this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd
            * this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd
         + this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY
            * this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY;
      double var13 = Math.sqrt(var21);
      double var23 = var1 * var1 + var5 * var5;
      double var15 = Math.sqrt(var23);
      long var25 = -4616189618054758400L;
      long var27 = 4604930618986332160L;
      var3 += this.m$$BLEpnWVH59L3Mi3XwqLhGw0FG7qNwkeISE8mGwyFzYbNTqPI9d0NRohcvvx1L1Gk0N4cKKxnMphZPeefkijUTow06p4uXa1SS * (-1.0 + var11 * 0.75);
      if (var13 > 0.0) {
         if (var3 < 0.0) {
            long var29 = -4631501856787818086L;
            double var17 = var3 * -0.1 * var11;
            var1 += this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd * var17 / var13;
            var3 += var17;
            var5 += this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY * var17 / var13;
         }

         if (var8 < 0.0F) {
            double var31 = var8;
            double var10000 = var15 * -MathHelper.sin(var31);
            long var33 = 4585925428558828667L;
            double var48 = var10000 * 0.04;
            var1 -= this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd * var48 / var13;
            long var35 = 4614388178203810202L;
            var3 += var48 * 3.2;
            var5 -= this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY * var48 / var13;
         }

         double var10001 = this.m$$2cnjqGw4b1gkkGL7Dv7Ugv6yuk8MoevsUiNnV5vyJPZOH3aFkcdnKBXNWcptDfkXp2SUweyPlzzZIc9UEwHIzmtzsfCcCYCHd / var13 * var15 - var1;
         long var37 = 4591870180066957722L;
         var1 += var10001 * 0.1;
         var10001 = this.m$$ZsudmPLnGuletjBVLHY5KqWtT4WXwRoONjwfGPq6DlHTgSyjXVacaKUMDSMSLc1m2bkWtylzaoWyx1Ds64XaNT4q0j4QMDXaY / var13 * var15 - var5;
         long var39 = 4591870180066957722L;
         var5 += var10001 * 0.1;
      }

      long var41 = 4607092346893369344L;
      this.m$$hLA6mtxG492NI7GxRzvgRiXOo187SmfGlfc76MvQFDXl7LY1Ocpq6gqYSv7cSohmjY6JaHpwg1yeQHihQew26onkpHr449tkR = var1 * 0.99F;
      long var43 = 4607002274986721280L;
      this.m$$yeO30i0AMJsh56LLVdCE70kYLsrvHME0PqpLewphLN8WPATGdATi13GJAHTqwCcUyDQ6JEGQ7A85fMod65MSje5rFtpajxJfC = var3 * 0.98F;
      long var45 = 4607092346893369344L;
      this.m$$xWA5yW0CLPD5Lb6rg5POEdgDab79auHykZn13lIEzYdDC7eLwUDfcsnsyJ7JC8NcuIr7OynoZB7Ffa6yvCyGqudmLEkFgmOEK = var5 * 0.99F;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var1, double var3, double var5, double var7, double var9, double var11
   ) {
      double var19 = var7 * var7 + var9 * var9 + var11 * var11;
      double var13 = Math.sqrt(var19);
      double var21 = var13 / MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2;
      int var24 = MathHelper.ceil(var21);
      byte var23 = 1;
      int var15 = Math.max(var23, var24);

      for (int var16 = 1; var16 <= var15; var16++) {
         double var17 = (double)var16 / var15;
         double var10001 = var1 + var7 * var17;
         double var10002 = var3 + var9 * var17;
         double var10003 = var5 + var11 * var17;
         int var32 = 154408160;
         double var30 = var10003;
         double var28 = var10002;
         double var26 = var10001;
         MioType0707 var25 = this;
         if (!var25.m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(var26, var28, var30, var32)) {
            return false;
         }
      }

      return true;
   }

   private boolean m$$aHs3UUiFAzCwuj8MiwTXrCwVtllo9EJQrMo697ImUojO3SPUul7YluhzGp58L2wAtsrHCG4SpwFpfbmjFJLKDTjF9tP8kzYR8(
      double var1, double var3, double var5, int var7, int var8
   ) {
      double var9 = this.m$$BNH3qRaAv9SMlay8QPwUgB86fNHftZn5Tv8TqHDwTUj1b5ehEQKbwq6rkJyUrRo3q1EzCapaukpMXWRWS9ZtQyyuvwWxdfKD4 * var7;
      double var11 = this.m$$qWaDM6Vi2evZ8JqB6fRHosxoHs9mr9mkvr70CJ2D9kF9YWpZXtLtSLFCaXowRHFqXaf8lNEm3NKIg03djOGJMXJpnUS43kR12 * var7;
      double var13 = var3 + this.m$$f9hau5FGuH95fiDZzj83LyJR3KlcupmTOwkN6PrBUyHiLAnCdzeDg2C2jPgPFXHvrBeGj2ZqbwMuWTttIIeRkePoXEE5GB7aO;
      double var10001 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.minX + var9;
      double var31 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.maxX + var9;
      double var29 = var10001;
      double var27 = var1;
      double var15 = MathHelper.clamp(var27, var29, var31);
      double var37 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.maxY;
      double var35 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.minY;
      double var33 = var13;
      double var17 = MathHelper.clamp(var33, var35, var37);
      var10001 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.minZ + var11;
      double var43 = this.m$$rYEu1YreG8TBpHbxFSrQTb4JHsNVsjLadgtpVijiAPd7v0SJQWLUM3wTRV1mmG0kFh9RB4iA2j3zQwYdi9OJKiGznvLZrwADn.maxZ + var11;
      double var41 = var10001;
      double var39 = var5;
      double var19 = MathHelper.clamp(var39, var41, var43);
      double var21 = var15 - var1;
      double var23 = var17 - var13;
      double var25 = var19 - var5;
      if (var21 * var21 + var23 * var23 + var25 * var25
         > this.m$$f84wyPPLsjFldg1KFK1uGc6hZAjfmUjloZltbP465HJKDdIroC9CXHLkSVIf2wexb6I5y5mk6d8SG4tP1YrqAzvpeWZdlQFqC
            * this.m$$f84wyPPLsjFldg1KFK1uGc6hZAjfmUjloZltbP465HJKDdIroC9CXHLkSVIf2wexb6I5y5mk6d8SG4tP1YrqAzvpeWZdlQFqC) {
         return false;
      }

      Vec3d var52 = new Vec3d(var15, var17, var19);
      double var50 = var5;
      double var48 = var13;
      double var46 = var1;
      MioType0707 var45 = this;
      return var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var48, var50, var52);
   }

   private double m$$QhCjMUBWhUkUavsO6T8LkmiRxkOz1VQD8FHvUlkbIXSj7aELdCG5E23dnAlynsmFGO08cVloy14XasL0YIDWZOWxW5QL2OUi8(
      double var1, double var3, double var5, int var7
   ) {
      double var8 = var1 - this.m$$4pMtyZNlpyVjZ5UD0eEOEWI46rB1UfLPj4nUaEn3fUmmcFh7TKgVgZB8Eq1SPfYDsCuNJtlJUHdlnZsUdo1SrbaGqyqxBh3R8;
      double var10 = var3 - this.m$$tXOgRoSiXMaSct4ggY3KWLy5ljXpJ6dCt321Qa9zgR6gzdxiJ2b5yQRvbeDjVbESskKjFyMxinR93xSHPicZ5mVeXRlBRqw9n;
      double var12 = var5 - this.m$$SZ2mZQFYMyGQK8AqcGEB1qDXrDYRPLSdAbrwUhUpOnkD00UjcP9h88xlIvegyeCANW8ACipZcRfEfLTn3HHZDtkpSqaOZJlCK;
      return var8 * var8 + var10 * var10 + var12 * var12;
   }

   private boolean m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(
      double var1, double var3, double var5, Vec3d var7
   ) {
      double var8 = var7.x - var1;
      double var10 = var7.y - var3;
      double var12 = var7.z - var5;
      double var20 = var8 * var8 + var10 * var10 + var12 * var12;
      double var14 = Math.sqrt(var20);
      double var22 = var14 / MioType0676.m$$75lODMOptS82iWOKuKRtOWf1AgNCwW3fYanUFCal8LBSx533nGcx8EuzFxHPsaQ2HOW1rklkhv4V1mv218SciwCcix23KzPar;
      int var25 = MathHelper.ceil(var22);
      byte var24 = 1;
      int var16 = Math.max(var24, var25);

      for (int var17 = 0; var17 < var16; var17++) {
         double var18 = (double)var17 / var16;
         double var10001 = var1 + var8 * var18;
         double var10002 = var3 + var10 * var18;
         double var31 = var5 + var12 * var18;
         double var29 = var10002;
         double var27 = var10001;
         MioType0707 var26 = this;
         if (!var26.m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(var27, var29, var31)) {
            return false;
         }
      }

      return true;
   }

   private boolean m$$MChJgjBg2hY8Q2kZlOjs4n24cODORWDUtD8E44k18oGHoKt0Ucwgw0RlOrLC5rBi6md4vLPvnjrSD5eQdM9lZQHTRSLSOLNcL(double var1, double var3, double var5) {
      double var15 = var1;
      int var7 = MathHelper.floor(var15);
      double var17 = var3;
      int var8 = MathHelper.floor(var17);
      double var19 = var5;
      int var9 = MathHelper.floor(var19);

      for (int var10 = var8 - 1; var10 <= var8; var10++) {
         int var24 = var9;
         int var23 = var10;
         int var22 = var7;
         MioType0707 var21 = this;

         for (Box var14 : var21.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var22, var23, var24)) {
            double var36 = var5;
            double var34 = var3;
            double var32 = var1;
            double var30 = var5;
            double var28 = var3;
            double var26 = var1;
            Box var25 = var14;
            if (var25.intersects(var26, var28, var30, var32, var34, var36)) {
               return false;
            }
         }
      }

      return true;
   }

   private boolean m$$ju0MBAlPqXELWgO7Lrwv0WRw9gk01FS1FrazU7SxCVCBVT3qga1RCWzuhiwW0Qg1VLngN6awte9WQtyjoYfsvAX4XsfDo6Tqn(
      double var1, double var3, double var5, int var7
   ) {
      double var8 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.minX + var1;
      double var10 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.minY + var3;
      double var12 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.minZ + var5;
      double var14 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.maxX + var1;
      double var16 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.maxY + var3;
      double var18 = this.m$$Ht4c0pFlJ9N39ph8m0I6xrtv915KMJa982dggBJ8f2zAS3xGnB8Lwkuu7IxEQuPp6okxjZvBPIC0xV6zq10vC0DMFKwppm9BO.maxZ + var5;
      double var33 = var8;
      int var20 = MathHelper.floor(var33);
      double var35 = var14;
      int var21 = MathHelper.ceil(var35) - 1;
      double var37 = var10;
      int var22 = MathHelper.floor(var37) - 1;
      double var39 = var16;
      int var23 = MathHelper.ceil(var39) - 1;
      double var41 = var12;
      int var24 = MathHelper.floor(var41);
      double var43 = var18;
      int var25 = MathHelper.ceil(var43) - 1;

      for (int var26 = var20; var26 <= var21; var26++) {
         for (int var27 = var24; var27 <= var25; var27++) {
            for (int var28 = var22; var28 <= var23; var28++) {
               int var48 = var27;
               int var47 = var28;
               int var46 = var26;
               MioType0707 var45 = this;

               for (Box var32 : var45.m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(var46, var47, var48)) {
                  double var60 = var18;
                  double var58 = var16;
                  double var56 = var14;
                  double var54 = var12;
                  double var52 = var10;
                  double var50 = var8;
                  Box var49 = var32;
                  if (var49.intersects(var50, var52, var54, var56, var58, var60)) {
                     return false;
                  }
               }
            }
         }
      }

      return true;
   }

   private Box[] m$$THYcZ5nTnihkahiuFYQmDrTf4eu2DCQtDnpapwACgMq3ituZ0u1wcZ9WmMCYJ0St7uiWbeOSyQXQRmNckZsMoQtSfvs77NBiM(int var1, int var2, int var3) {
      int var11 = var3;
      int var10 = var2;
      int var9 = var1;
      long var4 = BlockPos.asLong(var9, var10, var11);
      long var13 = var4;
      Long2ObjectOpenHashMap var12 = this.m$$oYGi0W6INCBUE06x6lfHDQG5T8qsoucOCAmuKdvMlqNRO9CpgXl057RI0mpw7Qi8eHB1XEuP7DyaxOVeXv9oJTL16gBeVgCtJ;
      Box[] var6 = (Box[])var12.get(var13);
      if (var6 != null) {
         return var6;
      }

      int var18 = var3;
      int var17 = var2;
      int var16 = var1;
      Mutable var15 = this.m$$slnClMJekyq4lkSF10p3xTzCzvXYjBOqlD6MbU4diX8pbgLGVa2AdIeUSu4R1p2ixljvrKo54rDdFHgrvkfekrTzpmGYkAF4f;
      var15.set(var16, var17, var18);
      Mutable var20 = this.m$$slnClMJekyq4lkSF10p3xTzCzvXYjBOqlD6MbU4diX8pbgLGVa2AdIeUSu4R1p2ixljvrKo54rDdFHgrvkfekrTzpmGYkAF4f;
      ClientWorld var19 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var10000 = ((World)var19).getBlockState((BlockPos)var20);
      ShapeContext var24 = this.m$$lEOvkK0dfpvVGQ8qWNG4oI44vd2LwCsjEuxopgkgpDy5v0pjGrvPPLS21Oqef8rDZZIfdYFU6SFLXUxii4gGpO7x0X3b8CpxZ;
      Mutable var23 = this.m$$slnClMJekyq4lkSF10p3xTzCzvXYjBOqlD6MbU4diX8pbgLGVa2AdIeUSu4R1p2ixljvrKo54rDdFHgrvkfekrTzpmGYkAF4f;
      ClientWorld var22 = m$$o8NtFeQDWZHEZxEhZxMzZc4l0Il9MmEdj9umv8WdjazlIB9QqVX2cyf3VgCttNBtnptLG9MNtqIVDDsGmZn83EjAikOKTgnmh.world;
      BlockState var21 = var10000;
      VoxelShape var25 = ((AbstractBlockState)var21).getCollisionShape((BlockView)var22, (BlockPos)var23, var24);
      List var7 = var25.getBoundingBoxes();
      List var26 = var7;
      if (var26.isEmpty()) {
         var6 = m$$SHBnJiBLdE928i6lpXgv50h2CJG64OYB3Y27Y9D689ZJduxVodo2QkX6SEbEoqWeeaIvMB3aNbMRAwATzAYLonctzvDvDsw69;
      } else {
         List var27 = var7;
         var6 = new Box[var27.size()];

         for (int var8 = 0; var8 < var6.length; var8++) {
            int var29 = var8;
            List var28 = var7;
            Box var10002 = (Box)var28.get(var29);
            double var10003 = var1;
            double var10004 = var2;
            double var35 = var3;
            double var33 = var10004;
            double var31 = var10003;
            Box var30 = var10002;
            var6[var8] = var30.offset(var31, var33, var35);
         }
      }

      Box[] var40 = var6;
      long var38 = var4;
      Long2ObjectOpenHashMap var37 = this.m$$oYGi0W6INCBUE06x6lfHDQG5T8qsoucOCAmuKdvMlqNRO9CpgXl057RI0mpw7Qi8eHB1XEuP7DyaxOVeXv9oJTL16gBeVgCtJ;
      var37.put(var38, var40);
      return var6;
   }

   private static CrashException a(CrashException var0) {
      return var0;
   }

   private static void a() {
      g[0] = "Q$cEZ\u001d_-$M]\u0006\u0012,i\f|\u001eS,'{\u000b+et\u001bAX9rr\nEu3n\u0016!xI7Ox\u0017\u0010}9O\u0010\u0014~\u007f\u0000\r\u0016%k\u000bFh;+mq\u0003Z\u0011\bnt=i/$\u007f{\u0016\b;\u000ea\u000b\u0000\n.>`k#Vu\u0007eQKKq9I|AOy\u001bId+up#lc";
      g[1] = double.class;
      h[1] = "java/lang/Double";
      g[2] = int.class;
      h[2] = "java/lang/Integer";
      g[3] = void.class;
      h[3] = "java/lang/Void";
      g[4] = "k\n\u0015wn\u000bk\n\u0002+b\u0004qA\u00025b\u0011v0Rl0P";
      g[5] = float.class;
      h[5] = "java/lang/Float";
      g[6] = ".\u0014'Pb?%\u001b6\u001f\u000120\u001d";
      g[7] = "a=*a\u0006\u001ca===\n\u0013{v=#\n\u0006|\u0007l{X";
      g[8] = boolean.class;
      h[8] = "java/lang/Boolean";
      g[9] = "P`t%|Z^i3-{A\u0013h~ld\u0005HB\u0017\u0011}Eq\\\u0000, `lI\n\fWDzI#:Vx\u007fU4|xEm\u007f4\u0006CS\fj\u0012\u000fsg\f3?+OFn=5\u007f&`tM9&Aw{G*zw^O7(,O]\t]\"\u0012]^\u000bB8\u001ff^d}*z}P\np.\u0000D";
      g[10] = "wa";
      g[11] = ">|<Edc t&\n\u0006\u007f'i";
      g[12] = "<Q;\u0004H[7^*K)U<U.\u0011";
      g[13] = "0\u0014,%rY>\u001dk-uBs\u001c&lXz\t7s|#a?;j=(U\u0015!@\u0018Cp,7{zi`j\u0001e\u0003Q\u0007;$z\u001fUZ$@o$Oc\f2E\u0004wo\u0007\t6+h\u0006;\b{\u001e\u007f}\u000b'v;(q$\u0004D\u0002RA+\u0015i\u0018LE\u0013;f,h\u007f\u0011\u0010v{CZ8$zx*";
      g[14] = "\u0017\u0007,6XI\u0017\u0007;jTF\rL;tTS\n=o,\u0003";
      g[15] = "=Ibe.43@%m)/~Ah,vj#j}[/\"$\u001c~0&o1~>n?\u000b3Z\u000fE\f);\u001d$[*\b>I\u0018d,?\u0006u\u001ez(+*_8}\ro\u0011Dta$\u0017*g}Q\u0015\n(j!b\u0014\u0015\u0001\u001a=D$>\bO\u000f9w6'A\b?\u0015c\u0007y\rMv#d`(nt";
      g[16] = "^\u0010\u0006\u0013E\u001dU\u001f\u0017\\/\u001eA\u0013\u001c\u0017";
      g[17] = long.class;
      h[17] = "java/lang/Long";
      g[18] = "9\"T\u0013'V2-E\\@T'&E\u0017{";
      g[19] = "t\rZj2|t\rM6>snFM(>fi7\u001fvf\"";
      g[20] = "'EA}>\u001d'EV!2\u0012=\u000eV?2\u0007:\u007f\u0001cfD";
      g[21] = "XqT\u001bB\u001aXqCGN\u0015B:CYN\u0000EK\u0014\u0005\u001bK";
      g[22] = "'\u0012S@\"\u0012'\u0012D\u001c.\u001d=YD\u0002.\b:(\u0014Y}M";
      g[23] = "a2?\u000b#xe/?\u001a>x& p\r9d|/}P!~f!bP\u0001~f!#1/{m%e1=tf\u000ep\r%\\i6";
      g[24] = "\t\u0016\u00167y(\t\u0016\u0001ku'\u0013]\u0001uu2\u0014,P*,";
      g[25] = "c\u001d\u0019Sa\u000fU8\u0019SvSY7\u0003\u0018vMY\"\u0004i'\u0012\u0000j";
      g[26] = "\u000bW@(\b'\u000bWWt\u0004(\u0011\u001cWj\u0004=\u0016m\u00065VvAQXg\u0016=:\u0000\u00075\\";
      g[27] = ";\u0016vx\u0001\u0013;\u0016a$\r\u001c!]a:\r\t&,4eT";
      g[28] = "e;fd\f7e;q8\u00008\u007fpq&\u0000-x\u0001 yRf";
      g[29] = "-F\fuqD-F\u001b)}K7\r\u001b7}^0|Jm$\u001d";
      g[30] = "rN,x\u0001 rN;$\r/h\u0005;:\r:otj`Y";
      g[31] = "\u0000]dF\u0016K\u0000]s\u001a\u001aD\u001a\u0016s\u0004\u001aQ\u001dg!QI\u0010";
      g[32] = "\u0018u 8D0\u0016|g0C+[}*qh\u001c\u0002Uk9fi:}KfA\u0018\u001at_3cgCWj>T\u000e\u0007'y!\u00181\u0017cf\u0003d\u001a;vh\u0012o\u00107'{?o\u0010-Ti?L\f\u0006qZ\u0012l\b0ggm`\u0016$re\u0014ghGwf\u0003\u001b\u0006\u0001@D9J9AE9\u0018a:!)K\u0018l";
      g[33] = "!k\\\u0001Y&=8\u000f\u00117  zW\u0018[\u0012w=\fE\u000eE6{\r\u0016W)vg\n\u007f";
      g[34] = "\r0\u0006.wbO4\u001dn\u000f~['\u00054cL\u000ff^b4\u001b\r4\u001a)m&Y+\t6\u000f Y$\u001f12tF7\u0000S";
      g[35] = "2{\u001c\u001b[\u007f}}\u001a[%(ai}ST(vl\u0011\u0001\u0018/o\u0005CZ]'0x@^O,\r";
      g[36] = "2\u000bHSaN%\u0005\u0015\u0016]\u00131\u0017M\t1!eU\u0014_`v0\u0006F\u00103\u0015,U\u0015\u0000]\u0018<\u000e\u0010Re\u000f2SUn";
      g[37] = "w}v\u0005\u0014n8{pEj7&\u0003(\u0003\u000b(6=g\u0005\rhH";
      g[38] = "H\u0010[d\u0019\u0010[\u0005\u0005\u0003\fX\u000b4tR\u0002&\u001a\u000ehe\b\u0014D\u0001Tb\u0014:v1QO\u0013(ITY~S8l1HO\u000f\fN\u0010KJ\"\u001bb\u0011\u000fb\u0015\tuPI:\u0016\u001fuYkf,?v*\fX\u0015KZ\tki\u00043|\u0019mS0.B._`;\u000fb\u000fm\u007f2\u001aY\u0013\u000b</>F-4:\u0004\u001b\u001c\u0004Z:\u000b\u0010\u0016h\rn\u0006OK\u0006\ra\rE'QYlR\u0018IQVgXtG\u0005Te\b\bZ\u0007I}i";
      g[39] = "-\u00106\fj8b\u00160L\u0014mv\u0003>\u000e\u0014<v\u0000-\u001b~cj\t+t";
      g[40] = "\u0001]qZiQ\u0000\u0006f[Xf FXj9_\u000b]4ae\r\u001a~V\u007fgm=Ym@=\fY~nI)\f=~3[\u0011o\u0015`Y\u0006'm-s`P%P&\u0000c\u0007\u0016Y*YFA\u0014N=QTg\u0000O;n8q\u001cQ$\u0001kA*ZX}nf\br\n\u0007X`\u0018_.yy\u0002\u0018D\u0004rI;3YXL8\\hJ\u0019\\\t\u00025[_Rg\u0002:PU>";
      g[41] = "#\u00130\u0019:v6\u0014 KPo!\u00151\u0015<]uQiOP7r\u00020\n:xp\u0007<r";
      g[42] = "_\\#IqRLI}.d\u001a\u001c},ecsmn\u0013N\\UmM2UF\bl\u0014\bMdWjT/is\u000fn}\u0000\u001eOvNy(Mkw`\u007f.\u0011h{tH\u0007a<{\n\u001f HHRAB7KOyw\u001c|E_RWUu\u0012Q_K`t\u007f@zov\u000bqqi\r}\b\u0014FkQ\u0014LU|\fYD \u0015`\u000b0_1\u0014hV\\\u001f-\u0013\u0001MM\u001e%Nm\rQ\u0019L\u0017lY\u000bH\"\u0017cR\u0001$7S;_PHwO<6";
      g[43] = "\u001aI_~\u0007<\t\\\u0001\u0019\u0012tY`LU\u0007f\u0011m\tR\u000b%8c\rb,\u0016?xRF\u00115\u0014sTi%\u0016:hqh\u0006\u0002M\tBh\u000f\u0003\u001anur)(\u0011]`AI&;cMA:g\u0014m~'\u000eg\u0010ZjE5h7\u000e\u0001}\u0017\u001e\u0016v\r]I\u0013\u0012sp$\u0013\u001d\t_Vt2\u001b5_0 \u001a7N]^ \u0015<D1\n}\u0019\"\u001a[Ua\u0010$u";
      g[44] = "\u001c)zP\u000e\t\u000f<$7\u001bA_\rUf\u0015?N7IQ\u001f\r\u00108uV\u0003#\"\bp{\u00041\u001dmxJD!8\bi{\u0018\u0015\u001a)j~5\u00026(.V\u0002\u0010!ih\u000e\u0001\u0006!`JR;&\"\u0013-l\u0002R\u000e0J]\u0013*( Lg'7\u0016\u0017~T,\u001666LK%\u0003\r**\b8'\u0012\u0014\u0015L\u0003W\u001a1y\f\u001fPs*h\r\u0017\r\u001fjt\n~\u0016\u000ek|W\u0012V\u0012l\u0015L\u0003W\u001a1y\f\u001fPs*h\r\u0017\r\u001fjt\n~\u0016\u000ek|W\u0012V\u0012l\u0015\tG\u0015\u0015lh\nC\u0007\u001eQ";
      g[45] = ".9\u000fd\u0013^=,Q\u0003\u0006\u0016m\u000e\u0019S%f$\u0006%s\u0019K\u001c(\u00103\\X8?YI_A;:#?3}\u0013!\u0012o\u0007y3\u000f\u001c^?j#\"\"3\rA\u001e; [\u0018\\3-+<=Y\u0007\u0004>i(H0\u0019\u0010F\rx!\u0004&e9a\u0001\u000b\u00183\u001aZ\u00048Z|=}?\u0001-C\u001ef\u001e\u0001`:\u000eUz-\u000e:\u0001^pAYn\f\u0001-/Ya\u0007\u000bA\u007fY{\u0005\u0007<|]i\u000e:";
      g[46] = "\u0016+2%nw\u0005>lB{?U),%b_!\u0016/\u0000Fi$\u0015\u0003x#J#,4\u001coJ\u0015,\u001c\u001dqy\u0015\u000f\u001f<\"\u007f32\u0014\bNh\u0019h\f:u|7<9>`Q\u00196$\u007fdU\u0005nf?$o!i\u0002:Sk\u0002i\u0012\u0006ey\u000560,TW\u0010\u000eg\u0007O.F>&/pb4\u0001]9c)\u001031y\u007f.y( xws\u0015h<\u007f\u001eh\u0004i4\"r(\u0018n]{s|B?3{|wHSg&pi\u001698:yoy";
      g[47] = "Rx5T\u0000eAmk3\u0015-\u0011\\\u001ab\u001bS\u0000f\u0006U\u0011a^i:R\rOlY?\u007f\n]S<7NJMvY&\u007f\u0016yTx%z;nxyaR\f|o8'\n\u000fjo1\u0005V5JlBbh\f>@a\u0005Y\u001dFfq\u0003c)[XF1P\"zxg\u0003O+oC{e\f6K\\EZ\u000eNj\\x0ALoP\u0000c^\u001f:QncQ\u00140=?$R\b\u007f\u0003p\"TH\u0001\u00039\"UM|\u0000=0^p";
      g[48] = "/\u0000\u0019q_6<\u0015G\u0016J~l\u00116m\u0014\u000f\u001d\u00198_]\u0019?\u0005\u0014&j3?$&ld-\u001e\u0004\u0012rHc\r:/lj5~IIWJ\u000f'\u001a1-t\n\u001d\u0005\u0012)~6=\u0018\u0004YWop<Lif.;\u00026]`n\u001b\u0000\tXW<*\u001d\u0014Xm\u0016\u00034*tac< Fu]\u0003\u001aHvmRh)\u0018\u001a-No@\u0003\u000b,F2,C\u0017+/)=B\u001fvCi!Ev/B={\u0014\u0018/M6qxLrA(/\u0012\u0013nH.@";
      g[49] = "p|}2$9ci#U1q3XR\u0004?\u000f\"bN35=|mr4)\u0013N]w\u0019.\u0001q8\u007f(n\u0011T]n\u00192%v|m\u001c\u001f2Z})4( M<ol+6M5M0\u0011\u0016NF*\u000e(bbeM?9\u001aDuK\u0005\r\u0007zBy6\u0006&ZcK)\u000f3a\u007f-j\u0012\u0017~A\u0012.)gvd~n5`\u001f\u007foo==s?shT&b>{58f~9\u0012.)gvd~n5`\u001f\u007foo==s?shT&b>{58f~9\u0012l92$h|l69.\u0004,l,;\"y/h>0\u001f";
      g[50] = "!BnW\u0005bgPk^}u|I\u0001A\u00004tOm\u0001\u001c3\u001dT|\u0000\u0014nq\u0014`\u0007}";
      g[51] = "y}; ?z?o>)G}\"kT6:,,p8v&+Ek)w.v)+5pG";
      g[52] = "[(OP4,H=\u00117!d\u0018*QP8\u0004l\u0015Ru\u001c2i\u0016~\ry\u0011n/Ii5\u0011X/ah+\"X\fbIx$~1i}\u00143TkqO/'z?DK:\nT5Y\n>\u000eHm\u001bJ~4lj\u007fO\t0Ojos?\"H5MY\u000e\f]\r\u001ar\u0015u\u000b=[Z*9y\u0002 [)#J>CGzpZP[J~!T<\u001bVyH\u000e4NM+\"Q(GKD";
      g[53] = "\u0013rza\u001f<\u001e`nc b\u001agweLPN#&: 8\tzo|\u001ew\u000f|/\u0002";
      g[54] = ")\u0002\u0005v:Xo\u0010\u0000\u007fBQ|\u001fj\"/[.\u0003\u0004\" P$oSv-\u000fy\u0001Sy&\u0005\u0015V\u0007tyX{V\b\u007fs4";
      g[55] = "P)I:u$E.Yh\u001f=R/H6s\u000f\u000ec\u0019Qd%\u0005:H=$9\u0002SS,%1_?\u00130\"XD.\u00128\u007f4\u00042\u0015Qp\"^8B-e%Nj(";
      g[56] = "\u001c%;\u0004\u000e]S#=Dp\fN'ZE\u001d\f\u001874E\u0012\u0007\u0012[j\r\u0019\u0018J78A\u001e\u0001#";
      g[57] = "\u007f\u001aeSG8l\u000f;4Rp<\u00127mw`TYjRZ-!\u001bgmX\u0000j\u0000UsF0R$IKt\u0017H K[j- :Krw\u0010h\u00003esdJ]SEm=l/X]\r\ri'Q\u0005u\u0000+Rn\fV9l^tNRf*.ns]\u0000aSl}k\u0001)\u0000qY\u000b\u0010_\u0019\nOJfy\u0002f\u000fVa\u0010\u0019w\u000e^<|Yk\t7'mXcT[gq_\n\rZ3+\u000ed\rU8!b0PY&\u007f\boLP \u0010";
      g[58] = "\u0004URR8r\u0017@\f5-:Gq}d#DVKaS)v\bD]T5X:tXy2J\u0005\u0011PHrZ tAy.n\u0002UB|\u0003y.T\u0006T4k9\u0015@\f7}9\u001cbP\r]:o\u0005n4)\u0016Lb_%Q0\\de\u0011L\u000ekVV\u001am.JdI\u0013x\u0015V\u0002\n\u000e\\\nh=N5,\u0002MQ\u000e)+kV@\u000f!v\u0007\u0016\\\bHm\u0016\u0017TU$-\n\u0010=\bv}\nUWGtx\u0006-\u0003\f0pVP\u0000\b\"{k";
      g[59] = "|k\u0014Y\u001f%-v\u0003K|%ql\u0017s\u001d=mV\u001fu\u001b<|n\u00159\u0017,*xI^L?khxB\u0001{\u007fj\u0014\u0002\u001d|\u0016";
      g[60] = "*(,BD'e*'L5'v*)\u001bY\u0015!mrF\fB`+s\u0015U. 7t|";
      g[61] = "8\u000bOQ67+\u001e\u00116#\u007f{\u0011]\u000e\u0003\u0019\u001e\u0017xO\u0016\u001e\u0013,Oqy\u0017-\f^\u000e\u0019\t(BOU~j\u0019(\u0019x<:%.\u001fm6\u0018\t8jh\u001ah.\u001cI\u000f\u001c\u0018\b\u0001]V',\bKyY\u007f\r\u0013\u0015Opx:(\u000fM\u0007\u0019\n+\u0002BQ\u0017=,\rifz\u0003,\u001dlQx\u000f.\u0015 M;i>\u0013L\r'nW\b]\f/3;HA\u000bF(*IIV*h6N \u000f+<l\u001fN\u000f$7fs\u001e\u000f>5j\u000e\u001d\u000b,>W";
      g[62] = "\r\u0018\u001aaw\u0017O\u001c\u0001!\u000f\u000b[\u000f\u0019{c9\u000fNB#3nM\u000eCuo\u0002\r\u0012D\u001c4\u0001I\t\u001b!`\u001eZ\u0016y";
      g[63] = "dn<a|Vqi,3\u0016Ofh=mz}2,e1\u0016Qv.4jz\u0011j)]qk\u0010bt11w\u0017\u000bo 0\u007fJg/<7\u0016Qv.4jz\u0011j)]qk\u0010bt11w\u0017\u000bo 0\u007fJg/<7\u0016\u00142l;7k\u00176~0\n";
      g[64] = "7\u0012]\u001b{\f)GH\u001e\u0018\u0004%Q3Ku@*\u001cT\u0010f\u0001:-\u0003Qq\u00071AQ\u001dv\u001eX\u001dBIc\u00154O\u000eNz|";
      g[65] = "Z\btx\u0007T]\u001fyikKV\u001akd\u0007y\u0002^2;P.\u0002\u000bd8\u0007@\u0002\u0004o2k\u0017V\t0o\u0005\u0017Y\u0002:\u0003RCT]gmRL_W\u000bb\u0005Q@\nqe\u0012\\Qf";
      g[66] = "2i^F\u001d\u0018,<KC~\u00070*0\u0016\u0013T/gWM\u0000\u0015?V\u0000\f\u0017\u00134:R@\u0010\n]";
      g[67] = "Fb\u0011gb\u0013\td\u0017'\u001cV\u0018n\u001d\u001f%@\u0016'\u001cq%O\u001d-p";
      g[68] = "E3USWS\u00077N\u0013/O\u0013$VIC}Ge\r\u0013\u0017*\u0005%\fGOFE9\u000b.TWD1VB\u0014KCXMS\u0015C\u001e4\rO\u0012*\u0005%\fGOFE9\u000b.";
      g[69] = "VWW*ei\u0005QX\"Z3KE|x'1Z\f}\b7+*\u0014\u0007s6;\b\n}!\u001f8)\u0013X\u0002\u0013\u0013\u0006\u0002Dw\u00049,\u0003D&;(\\\u0015h\n8\u0015,\u0014w\u0016\u001d:Y+tqf&W\u0002~y\b:W\u0007\u0004pc'%\u000bd\u000b>\u0013_\u0013f\u0005'2#XHp9=\u0019&c\u0015\u001085\u001b{Hc;\bRU&c4\u0003X9s5)\u001d\u000b\u0004'*:\u0002i";
      g[70] = "e(5T\u0001\u0000v=k3\u0014H&\u0015\u0011S3\u000bh\u001a5\t\u00115:\t`P#\u0000M2!\u000f\u0017^6;\u001d\u007f6>U\u001c\u0007O=TGlfPHTm\u001f\u001aT2\u00182\r1L\u001e\u001b2\n>t\u000b Am y\u0010Zo<fM5<t68I*(7=\u0003_4Un\u0002\u0003s->Q\u0014\u0001t5\"a\u0014ZH\f^c06\b\u0010Y\n+'\t\u0018\u0004fk;\u000eq\u001fwj3S\u001d_kmZ\rH\u001clm'\u000eL\u000egP";
      g[71] = "I\u0013b\u001eLgU@1\u000e\"aH\u0002i\u0007NS\u001fE2Y\u001d\u0004^\u00033\tBh\u001e\u001f4`";
      g[72] = "\u0015;\u0014J\u0003qL2\u001cBle\u001a,\u0018]\u0000WGkB\u0002lb\u001a-\u0018D\u0014j\u000f,\u0018:\u000fg\u0011:\u0002ZWl\u0007ax";
      g[73] = "> phqB-5.\u000fd\n}(\"VA\u001a\u0015c\u007filW`!rVnz+:@HpJ\u0013\u001e\\pBm\t\u001a^`\\Wa\u0000^IAj):&^E\u001e\u000bgF~[G-\u0015Mf;w(\u001dD>Czjh{7`C-daud\u001ck\u0014{Hkz iyF]{h:db=j\u001e#\u001ft|\u001c88s4`\u001bQ#b5hF=c~2\u0001],bvom\u001d0e\u001f6lIj4q6cB`X&bn\u001d=6&me\u0017Qb{a{I;=gh}&";
      g[74] = "v!gwK^4%|73B 6dm_ptw?4\t'67>cSKv+9\n\bH20f7\\W!/\u0004";
      g[75] = "\u001c7\u001dT\rV\u000f\"C3\u0018\u001e_p#L@P\r=\u0010sG\u007fN*3^CV(*BH\u0007{H\u0013\u001dq&]\u0010.\u0000XGh(0Nq\f\u000eL71\u000f\u0018OH(Ob\u0013]\u001e\nK\u000b\u0017\\-/Bz\u000fq*\b4\f\u0014W\u000e6(M\u001fv\u0018\u00119LAJN \u001do'c\u0014,0S:Q\u0013\u0015r\n\u0010]H#\u001c\n\u001fVBOL\n\u0005TN2O\u000e\u0017_s";
      g[76] = "@l\u0006L~u\\?U\\\u0010sA}\rU|A\u0016:V\u000b \u0016W|W[pz\u0017`P2";
      g[77] = ">T=\u0007G3+S-U-*<R<\u000bA\u0018h\u0016eP-4,\u00145\fAt0\u0013\\\u0003W.:D \u0016P>h.";
      g[78] = "J10\u0005\r<A7(\u00023>Kw&\u0018H)&0&\r\b(H0)\u0006\u0002D\u001fd$Y_*\u001fk/S3";
      g[79] = "{\u0019\n\u001c\u0013\u0012#\u0012\u001cGi\u0017u\u0002\f\u0011\u0005%\"@UGUr|\u000e]HR\u0010}\u000f\u000eGi\u0010u\u0003\f\b\u0011\u0018`\u0002\fv\u0007\u0012}CPN\u0010\u001c \u0006l\u0012\u0000\u001f{AW\u001f\u0012\u000by~";
      g[80] = "]\u0016SK.iN\u0003\r,;!\u001e\u0007|WePo\u000fre,FM\u0013^\u001c\u001blM2lV\u0015rl\u0012XH9<\u007f,eV\u001bj\f_\u0003m;PU\f{\u0017\u0005Uo\u0013X\u0013\u000fiO\u000eNc&0\u0002*\u0006S\u0017qI\u0014|g\u00111i\u0016Cb&cX\u000b^b\u001cIq\"`N\u0010<N6\fO,\\h^<W#7[\u000eP\u0017?02\u0015A\u00167m^U]\u0011^vOTUL26SS<\u00153b\t\u0002R\u0015<i\u0003n\u0005A16^\u0000\u0005N:<2P\u0005T80OS\u0001F3\r";
      g[81] = "%Lt%\u0011y\"I~qzn%Krz\u0016\\s\u000f(&C\u000b3J(t\u001agsV/\u001d\u0001vr^rqAju7i`@b([)|G\u000b'Msv\u0010w2Jc$z";
      g[82] = ":\u0006Zl\u0003Mx\u0002\n+2N(O)w\u0003a[><C_iE>#mH\u0016\\\u0012#uneB\b_ yVJ\f\u0017T\u000fib-9ZPv<]^@]K{,\u001fhH\u0014\\Z5Ho\u0012Y*:!\u0002Yt\bXwUGo96H[V{\tVzs\u0017|S]Prut\u0018\u001bz\nE{][\u0011\u000bFkX\u000b\u007f\u000bI`Rg,\f@e\u001b\rc\u000eEic";
      g[83] = "\nDC>?\u001e\u0001B[9\u0001\u001c\u000b\u0002U#z\u000b,\rD4zf_\u0011Wbm\b_\u001e\\h\u0001_\u000b\u0013\u00035o_\u0004\u0018\tY";
      g[84] = "d\u0014bSrZ+\u0016i]\u0003Z8\u0016g\nohlZ<R<?8Uh]dRiRi\u000b\u0003R.\f?\u0006qU+\u0006km";
      g[85] = "+dbkC1mvgb;8~y\r=T\"mk0iK1r\t6iD'u4bvW8\u00172byA?*f}j^]";
      g[86] = "o\\\u001fc\u0005j-XO$4i}\u0015NS\tF\u0011Gf$vT\u0015iHb\u000e3\u001aUnOO6\u0012yyp{2+fOZ}S=bZ&]U\u0014wK@lw#\u0001\u001cw\tPhT~%mp:wH \u007fk\bPKz}b!R{%EVhAEYQ}+A\u001b^WO\u0013RI&^bj\u0002[\u001e\ra>\u0002Np\rn5\b\"!Pbn\u0000^sMk`9";
      g[87] = "z\u0000&M\u0004\u0004<\u0012#D|\r'\u000bI[\u0001R/\r%\u001b\u001dUF\u00164\u001a\u0015\b*V(\u001d|\u0013;W @\u0010S'PI";
      g[88] = "W\u000e=\u0014^q\u0011\u001c8\u001d&f\u0012\u0019.y]`Q\n2\u0015\u001d|Vc)\u0004\u001ct\u000b\u000fi\u0018\u001b\u001d";
      g[89] = "\u0015\u0014r/\u0016;\u001d\u0001s/h&\u001a\u0005o(\u0004\u0014NA7qTCN\u0014`t\u0004-N\u001bk~hz\u001a\u00164#\u0006z\u0015\u001d>OQ.\u0018Bc!Q!\u0013H\u000f$\u0005\u007f\u0005Hh\u007f\u0016>\u0015y";
      g[90] = "\u0006\u0011\u0002TP\u001fD\u0015\u0019\u0014(\u0003P\u0006\u0001ND1\u0004GZ\u0015\u0019fF\u0007[@H\n\u0006\u001b\\)S\u001b\u0007\u0013\u0001E\u0013\u0007\u0000z\u001aT\u0012\u000f]\u0016ZH\u0015f";
      g[91] = "\u001c\by\u0018nh\u0002]l\u001d\rs\u0017Z~Y\r\"\u0017YmLg}\u000bPk#";
      g[92] = "?\u0016.o\\zp\u0014%a-zc\u0014+6AH4Sph\u001d\u001fu\u0015q8Ms5\tvQ";
      g[93] = "JY\rK=\f\b]\u0016\u000bE\u0010\u001cN\u000eQ)\"H\u000fU\u000bzu\nOT_%\u0019JSS6|\u0018\u001e\t\u0002X|\u0017\u0015\u0003n";
      g[94] = "u5>m]/:38-#p1\u0006:m_`JufmE,7vb\u007fN\u0011";
      g[95] = "h\u00117SiU;K)W\u0004T.\u0005\u0019nUZP\u0014#rbPbJ,NeLLx\u001cKHK^GyCy\u000bNb\u001cRHWz@=QMzml<\u0015eM\u007f{}S=Ni{tqatIx\u0007\u0016_M=T$qn\\Er4wThXL\u0003Egcyl\"wxjlW>\u0011;wHH\u0000.?^}S'\u0013kAnLE\u0015kNxKxAt]g)~A{K`\u0014*^hT\u0002\u0012*Q~S?F5Ba1?\u0017.O|[p\u0015+C\u0004\f<B$VnC>G(.";
      g[96] = "c_*B\u0017i,]!Lfi?]/\u001b\n[o\u001f~LW\f)\\u\u0015\u0006`i@r|";
      g[97] = "%\u001e\f\u0001sA6\u000bRff\tf\b/$fi7\"3\u0004[Z14,\fd\u0018+\u0000X^Ce\u0014\t9\nA\u007f+9!'`]\u0007\u0019,^;x W\u00048X\\'\u001cR>[J\u0014V8\u000b<\u001cu!.(LE\u0007\f%]8e4)R?AA\u000f*\t^_\u007f\u000fX\u0011\u001d9Y2:_\u0017\\G\u0013\\cX:],[\u001e[>O'fZ\u000bl\u001e&\bZ\u0004g\u0014J\\\u0007\byJ \u0003\u001b\u0001\u007f%";
      g[98] = "NFxP|.\fBc\u0010\u00042\u0018Q{Jh\u0000L\u0010 \u001d8W\u000eP!Dd;NL&-=:\u001a\u0016wC=5\u0011\u001c\u001b";
      g[99] = "lfTnM9p5\u0007~#?mw_wO\r=;\u0005!#5zjTz_ }z\u0006\u0010";
      g[100] = "c//olW,-$a\u001dW?-*6qehjqh\"2),p8}^i0wQ";
      g[101] = "0C3bv]#Vm\u0005c\u0015sA-bzu\u0007~.G^C\u0002}\u0002?;`\u0005D5[w`3D\u001dZiS3g\u001e{:U\u0015Z\u0015OVB?\u0000\r}mV\u0011T8yx{?^%8|\u007f#\u0006gx<E\u0007\u0001\u0003}KA$\u0001\u0013A}S#^1kL}6ff@W\u0004`V'hhH\u0012i\\~{\u00036[0>g\u0004_@!?oY3\u0000=8\u0006B\"\u00015ej\u0002>\u0006\\;?A9\u0006!8;S2;fahC0Q9}aE_";
      g[102] = "@-ujQ\u0012G(\u007f>:\u000bJ3k\u0005\u0000Y\u001di\u0013iU\u001fW4.=J\fHV";
   }

   static {
      long[] var52 = new long[]{
         89670967224818994L,
         -5713569080840376126L,
         3711085187860208052L,
         996660021193023996L,
         -7630772273710586395L,
         -3972214467738392853L,
         -2565596696123103967L,
         -5902261424414123826L,
         7002295774179415521L,
         7739873485874023859L,
         4241366066176165775L,
         -2333834386279040944L,
         7739598370247339956L,
         2768256837477295337L,
         1630347189442639721L,
         -3229373475802250399L,
         4478949674030075772L,
         2357048950570760672L,
         -6382273637054703257L,
         942486689565870715L,
         1151199620627765757L,
         5979961692950305994L,
         7904332907919424005L,
         2115855198433502788L,
         -2322036402073070721L,
         -4051464686330235207L,
         -7838496302670290784L,
         -6553297314465195670L,
         7900467415477360319L,
         -8124231845151433842L,
         -3742816130258678442L,
         -3916667278245804212L,
         7365446015884735022L,
         -5148026102152919935L,
         8059008360976784068L,
         -5180643172188812636L,
         -9152188792038181890L,
         -214587381276702408L,
         -333045357186809380L,
         4795012694710719838L,
         8916522198928676676L,
         7791313005330444069L,
         -6147406541719468690L,
         -3600998596786581470L,
         -2059428233757665893L,
         1051738610350447308L,
         -3745924762129839702L,
         -3624985628779861685L,
         3237711106066474799L,
         -6108551968894644901L,
         -9119355289844289435L,
         2731725474723197444L,
         8798290776340954382L,
         -5387079298740796301L,
         -421538999193290985L,
         -833656224118031169L,
         -5467261731749849223L,
         -3201467010999695659L,
         8064267305430728136L,
         -5327424006557620931L,
         -6802658337215269941L,
         -8272510930336456886L,
         -6249757960987788819L,
         -4227908135827367596L,
         -4620550154029670589L,
         105494687322283421L,
         6515552515128693188L,
         3118360598446703868L,
         7301030883674609447L,
         -2933697357614363349L,
         664311904986226385L,
         490950978352684936L,
         -979234066433919356L,
         -7401201932365769821L,
         2260603571806459559L,
         -4177576921783207410L,
         7262580038655671521L,
         -1941814054276104003L,
         5224349067812011299L,
         1698537214968417625L,
         -1248956958022736850L,
         5510237234959357785L,
         -19548371538730578L,
         3164858332185294839L,
         -8965689397766950731L,
         -3510713994745802361L,
         5045843955615918632L,
         -8534385396420064405L,
         4140500667300923242L,
         -1716087200937335813L,
         6493713340442925991L,
         -5353460720279760892L,
         -8980966219606942516L,
         2163361879810698555L,
         -983552538934109742L,
         4862484391659938398L,
         -6709885952304564502L,
         2582596096228287313L,
         3390517167134469630L,
         -5044804950238952097L,
         1684139224961007338L,
         5349458306113800793L,
         -7562796953131098527L,
         -4316340854566002634L,
         -2095491421017638560L,
         6339113574802378680L,
         7145944749161246277L,
         -6331098880377507224L,
         -3045467231521208774L,
         -6118498640068582794L,
         4332820866277900318L,
         8073353978082578657L,
         -6821558340547500289L,
         -4139571157435693138L,
         -2416322469060619994L,
         -196137907642057747L,
         -8154699212631432175L,
         -3206209567155259793L
      };
      c = var52;
      Integer[] var53 = new Integer[118];
      d = var53;
      long[] var54 = new long[]{
         7495323556365087173L,
         5464989626783036247L,
         -2737101942726095413L,
         2540142362490527287L,
         7745819062922438303L,
         1830116249554932514L,
         8259579521031153939L,
         8806189746446085290L,
         5164918349007836286L,
         8471222323863599592L,
         8046940580925020444L,
         1918881677546429360L,
         4467157407979217994L,
         7672788608692049133L,
         2298195208000996833L,
         -4634706312386016024L,
         7599000541235474018L,
         8139353645132692737L,
         2089418522799676513L,
         5254328752316513757L,
         818657669923515569L,
         7185508056609338386L,
         54522827028420937L,
         111959931176522705L,
         5110220740387111812L,
         8610278803889963453L,
         227687490678504975L,
         7856462888748123690L,
         674735176298784147L,
         6365375149689749960L,
         421291618130371281L,
         1901857485436912300L,
         438749935570045139L,
         7439616986282532447L,
         8300391314529462449L,
         8353679407831078410L,
         1666075291639277806L,
         1647807128299880888L,
         7568128555161156823L,
         1820496700703369138L,
         7900780738407317143L,
         8350567565472414950L,
         4279448248595517713L,
         5277013929279783572L,
         -6690657599761917517L,
         4863014281459172408L,
         4551578958383522345L,
         9144839115033034616L,
         187976758399055820L,
         188714921634803880L,
         2197681442285552347L,
         7119094307449634595L,
         740715572006031792L,
         5693840440936953533L,
         4207830315868765858L
      };
      e = var54;
      Long[] var55 = new Long[55];
      f = var55;
      Object[] var56 = new Object[]{
         "Q$cEZ\u001d_-$M]\u0006\u0012,i\f|\u001eS,'{\u000b+et\u001bAX9rr\nEu3n\u0016!xI7Ox\u0017\u0010}9O\u0010\u0014~\u007f\u0000\r\u0016%k\u000bFh;+mq\u0003Z\u0011\bnt=i/$\u007f{\u0016\b;\u000ea\u000b\u0000\n.>`k#Vu\u0007eQKKq9I|AOy\u001bId+up#lc",
         double.class,
         int.class,
         void.class,
         "k\n\u0015wn\u000bk\n\u0002+b\u0004qA\u00025b\u0011v0Rl0P",
         float.class,
         ".\u0014'Pb?%\u001b6\u001f\u000120\u001d",
         "a=*a\u0006\u001ca===\n\u0013{v=#\n\u0006|\u0007l{X",
         boolean.class,
         "P`t%|Z^i3-{A\u0013h~ld\u0005HB\u0017\u0011}Eq\\\u0000, `lI\n\fWDzI#:Vx\u007fU4|xEm\u007f4\u0006CS\fj\u0012\u000fsg\f3?+OFn=5\u007f&`tM9&Aw{G*zw^O7(,O]\t]\"\u0012]^\u000bB8\u001ff^d}*z}P\np.\u0000D",
         "wa",
         ">|<Edc t&\n\u0006\u007f'i",
         "<Q;\u0004H[7^*K)U<U.\u0011",
         "0\u0014,%rY>\u001dk-uBs\u001c&lXz\t7s|#a?;j=(U\u0015!@\u0018Cp,7{zi`j\u0001e\u0003Q\u0007;$z\u001fUZ$@o$Oc\f2E\u0004wo\u0007\t6+h\u0006;\b{\u001e\u007f}\u000b'v;(q$\u0004D\u0002RA+\u0015i\u0018LE\u0013;f,h\u007f\u0011\u0010v{CZ8$zx*",
         "\u0017\u0007,6XI\u0017\u0007;jTF\rL;tTS\n=o,\u0003",
         "=Ibe.43@%m)/~Ah,vj#j}[/\"$\u001c~0&o1~>n?\u000b3Z\u000fE\f);\u001d$[*\b>I\u0018d,?\u0006u\u001ez(+*_8}\ro\u0011Dta$\u0017*g}Q\u0015\n(j!b\u0014\u0015\u0001\u001a=D$>\bO\u000f9w6'A\b?\u0015c\u0007y\rMv#d`(nt",
         "^\u0010\u0006\u0013E\u001dU\u001f\u0017\\/\u001eA\u0013\u001c\u0017",
         long.class,
         "9\"T\u0013'V2-E\\@T'&E\u0017{",
         "t\rZj2|t\rM6>snFM(>fi7\u001fvf\"",
         "'EA}>\u001d'EV!2\u0012=\u000eV?2\u0007:\u007f\u0001cfD",
         "XqT\u001bB\u001aXqCGN\u0015B:CYN\u0000EK\u0014\u0005\u001bK",
         "'\u0012S@\"\u0012'\u0012D\u001c.\u001d=YD\u0002.\b:(\u0014Y}M",
         "a2?\u000b#xe/?\u001a>x& p\r9d|/}P!~f!bP\u0001~f!#1/{m%e1=tf\u000ep\r%\\i6",
         "\t\u0016\u00167y(\t\u0016\u0001ku'\u0013]\u0001uu2\u0014,P*,",
         "c\u001d\u0019Sa\u000fU8\u0019SvSY7\u0003\u0018vMY\"\u0004i'\u0012\u0000j",
         "\u000bW@(\b'\u000bWWt\u0004(\u0011\u001cWj\u0004=\u0016m\u00065VvAQXg\u0016=:\u0000\u00075\\",
         ";\u0016vx\u0001\u0013;\u0016a$\r\u001c!]a:\r\t&,4eT",
         "e;fd\f7e;q8\u00008\u007fpq&\u0000-x\u0001 yRf",
         "-F\fuqD-F\u001b)}K7\r\u001b7}^0|Jm$\u001d",
         "rN,x\u0001 rN;$\r/h\u0005;:\r:otj`Y",
         "\u0000]dF\u0016K\u0000]s\u001a\u001aD\u001a\u0016s\u0004\u001aQ\u001dg!QI\u0010",
         "\u0018u 8D0\u0016|g0C+[}*qh\u001c\u0002Uk9fi:}KfA\u0018\u001at_3cgCWj>T\u000e\u0007'y!\u00181\u0017cf\u0003d\u001a;vh\u0012o\u00107'{?o\u0010-Ti?L\f\u0006qZ\u0012l\b0ggm`\u0016$re\u0014ghGwf\u0003\u001b\u0006\u0001@D9J9AE9\u0018a:!)K\u0018l",
         "!k\\\u0001Y&=8\u000f\u00117  zW\u0018[\u0012w=\fE\u000eE6{\r\u0016W)vg\n\u007f",
         "\r0\u0006.wbO4\u001dn\u000f~['\u00054cL\u000ff^b4\u001b\r4\u001a)m&Y+\t6\u000f Y$\u001f12tF7\u0000S",
         "2{\u001c\u001b[\u007f}}\u001a[%(ai}ST(vl\u0011\u0001\u0018/o\u0005CZ]'0x@^O,\r",
         "2\u000bHSaN%\u0005\u0015\u0016]\u00131\u0017M\t1!eU\u0014_`v0\u0006F\u00103\u0015,U\u0015\u0000]\u0018<\u000e\u0010Re\u000f2SUn",
         "w}v\u0005\u0014n8{pEj7&\u0003(\u0003\u000b(6=g\u0005\rhH",
         "H\u0010[d\u0019\u0010[\u0005\u0005\u0003\fX\u000b4tR\u0002&\u001a\u000ehe\b\u0014D\u0001Tb\u0014:v1QO\u0013(ITY~S8l1HO\u000f\fN\u0010KJ\"\u001bb\u0011\u000fb\u0015\tuPI:\u0016\u001fuYkf,?v*\fX\u0015KZ\tki\u00043|\u0019mS0.B._`;\u000fb\u000fm\u007f2\u001aY\u0013\u000b</>F-4:\u0004\u001b\u001c\u0004Z:\u000b\u0010\u0016h\rn\u0006OK\u0006\ra\rE'QYlR\u0018IQVgXtG\u0005Te\b\bZ\u0007I}i",
         "-\u00106\fj8b\u00160L\u0014mv\u0003>\u000e\u0014<v\u0000-\u001b~cj\t+t",
         "\u0001]qZiQ\u0000\u0006f[Xf FXj9_\u000b]4ae\r\u001a~V\u007fgm=Ym@=\fY~nI)\f=~3[\u0011o\u0015`Y\u0006'm-s`P%P&\u0000c\u0007\u0016Y*YFA\u0014N=QTg\u0000O;n8q\u001cQ$\u0001kA*ZX}nf\br\n\u0007X`\u0018_.yy\u0002\u0018D\u0004rI;3YXL8\\hJ\u0019\\\t\u00025[_Rg\u0002:PU>",
         "#\u00130\u0019:v6\u0014 KPo!\u00151\u0015<]uQiOP7r\u00020\n:xp\u0007<r",
         "_\\#IqRLI}.d\u001a\u001c},ecsmn\u0013N\\UmM2UF\bl\u0014\bMdWjT/is\u000fn}\u0000\u001eOvNy(Mkw`\u007f.\u0011h{tH\u0007a<{\n\u001f HHRAB7KOyw\u001c|E_RWUu\u0012Q_K`t\u007f@zov\u000bqqi\r}\b\u0014FkQ\u0014LU|\fYD \u0015`\u000b0_1\u0014hV\\\u001f-\u0013\u0001MM\u001e%Nm\rQ\u0019L\u0017lY\u000bH\"\u0017cR\u0001$7S;_PHwO<6",
         "\u001aI_~\u0007<\t\\\u0001\u0019\u0012tY`LU\u0007f\u0011m\tR\u000b%8c\rb,\u0016?xRF\u00115\u0014sTi%\u0016:hqh\u0006\u0002M\tBh\u000f\u0003\u001anur)(\u0011]`AI&;cMA:g\u0014m~'\u000eg\u0010ZjE5h7\u000e\u0001}\u0017\u001e\u0016v\r]I\u0013\u0012sp$\u0013\u001d\t_Vt2\u001b5_0 \u001a7N]^ \u0015<D1\n}\u0019\"\u001a[Ua\u0010$u",
         "\u001c)zP\u000e\t\u000f<$7\u001bA_\rUf\u0015?N7IQ\u001f\r\u00108uV\u0003#\"\bp{\u00041\u001dmxJD!8\bi{\u0018\u0015\u001a)j~5\u00026(.V\u0002\u0010!ih\u000e\u0001\u0006!`JR;&\"\u0013-l\u0002R\u000e0J]\u0013*( Lg'7\u0016\u0017~T,\u001666LK%\u0003\r**\b8'\u0012\u0014\u0015L\u0003W\u001a1y\f\u001fPs*h\r\u0017\r\u001fjt\n~\u0016\u000ek|W\u0012V\u0012l\u0015L\u0003W\u001a1y\f\u001fPs*h\r\u0017\r\u001fjt\n~\u0016\u000ek|W\u0012V\u0012l\u0015\tG\u0015\u0015lh\nC\u0007\u001eQ",
         ".9\u000fd\u0013^=,Q\u0003\u0006\u0016m\u000e\u0019S%f$\u0006%s\u0019K\u001c(\u00103\\X8?YI_A;:#?3}\u0013!\u0012o\u0007y3\u000f\u001c^?j#\"\"3\rA\u001e; [\u0018\\3-+<=Y\u0007\u0004>i(H0\u0019\u0010F\rx!\u0004&e9a\u0001\u000b\u00183\u001aZ\u00048Z|=}?\u0001-C\u001ef\u001e\u0001`:\u000eUz-\u000e:\u0001^pAYn\f\u0001-/Ya\u0007\u000bA\u007fY{\u0005\u0007<|]i\u000e:",
         "\u0016+2%nw\u0005>lB{?U),%b_!\u0016/\u0000Fi$\u0015\u0003x#J#,4\u001coJ\u0015,\u001c\u001dqy\u0015\u000f\u001f<\"\u007f32\u0014\bNh\u0019h\f:u|7<9>`Q\u00196$\u007fdU\u0005nf?$o!i\u0002:Sk\u0002i\u0012\u0006ey\u000560,TW\u0010\u000eg\u0007O.F>&/pb4\u0001]9c)\u001031y\u007f.y( xws\u0015h<\u007f\u001eh\u0004i4\"r(\u0018n]{s|B?3{|wHSg&pi\u001698:yoy",
         "Rx5T\u0000eAmk3\u0015-\u0011\\\u001ab\u001bS\u0000f\u0006U\u0011a^i:R\rOlY?\u007f\n]S<7NJMvY&\u007f\u0016yTx%z;nxyaR\f|o8'\n\u000fjo1\u0005V5JlBbh\f>@a\u0005Y\u001dFfq\u0003c)[XF1P\"zxg\u0003O+oC{e\f6K\\EZ\u000eNj\\x0ALoP\u0000c^\u001f:QncQ\u00140=?$R\b\u007f\u0003p\"TH\u0001\u00039\"UM|\u0000=0^p",
         "/\u0000\u0019q_6<\u0015G\u0016J~l\u00116m\u0014\u000f\u001d\u00198_]\u0019?\u0005\u0014&j3?$&ld-\u001e\u0004\u0012rHc\r:/lj5~IIWJ\u000f'\u001a1-t\n\u001d\u0005\u0012)~6=\u0018\u0004YWop<Lif.;\u00026]`n\u001b\u0000\tXW<*\u001d\u0014Xm\u0016\u00034*tac< Fu]\u0003\u001aHvmRh)\u0018\u001a-No@\u0003\u000b,F2,C\u0017+/)=B\u001fvCi!Ev/B={\u0014\u0018/M6qxLrA(/\u0012\u0013nH.@",
         "p|}2$9ci#U1q3XR\u0004?\u000f\"bN35=|mr4)\u0013N]w\u0019.\u0001q8\u007f(n\u0011T]n\u00192%v|m\u001c\u001f2Z})4( M<ol+6M5M0\u0011\u0016NF*\u000e(bbeM?9\u001aDuK\u0005\r\u0007zBy6\u0006&ZcK)\u000f3a\u007f-j\u0012\u0017~A\u0012.)gvd~n5`\u001f\u007foo==s?shT&b>{58f~9\u0012.)gvd~n5`\u001f\u007foo==s?shT&b>{58f~9\u0012l92$h|l69.\u0004,l,;\"y/h>0\u001f",
         "!BnW\u0005bgPk^}u|I\u0001A\u00004tOm\u0001\u001c3\u001dT|\u0000\u0014nq\u0014`\u0007}",
         "y}; ?z?o>)G}\"kT6:,,p8v&+Ek)w.v)+5pG",
         "[(OP4,H=\u00117!d\u0018*QP8\u0004l\u0015Ru\u001c2i\u0016~\ry\u0011n/Ii5\u0011X/ah+\"X\fbIx$~1i}\u00143TkqO/'z?DK:\nT5Y\n>\u000eHm\u001bJ~4lj\u007fO\t0Ojos?\"H5MY\u000e\f]\r\u001ar\u0015u\u000b=[Z*9y\u0002 [)#J>CGzpZP[J~!T<\u001bVyH\u000e4NM+\"Q(GKD",
         "\u0013rza\u001f<\u001e`nc b\u001agweLPN#&: 8\tzo|\u001ew\u000f|/\u0002",
         ")\u0002\u0005v:Xo\u0010\u0000\u007fBQ|\u001fj\"/[.\u0003\u0004\" P$oSv-\u000fy\u0001Sy&\u0005\u0015V\u0007tyX{V\b\u007fs4",
         "P)I:u$E.Yh\u001f=R/H6s\u000f\u000ec\u0019Qd%\u0005:H=$9\u0002SS,%1_?\u00130\"XD.\u00128\u007f4\u00042\u0015Qp\"^8B-e%Nj(",
         "\u001c%;\u0004\u000e]S#=Dp\fN'ZE\u001d\f\u001874E\u0012\u0007\u0012[j\r\u0019\u0018J78A\u001e\u0001#",
         "\u007f\u001aeSG8l\u000f;4Rp<\u00127mw`TYjRZ-!\u001bgmX\u0000j\u0000UsF0R$IKt\u0017H K[j- :Krw\u0010h\u00003esdJ]SEm=l/X]\r\ri'Q\u0005u\u0000+Rn\fV9l^tNRf*.ns]\u0000aSl}k\u0001)\u0000qY\u000b\u0010_\u0019\nOJfy\u0002f\u000fVa\u0010\u0019w\u000e^<|Yk\t7'mXcT[gq_\n\rZ3+\u000ed\rU8!b0PY&\u007f\boLP \u0010",
         "\u0004URR8r\u0017@\f5-:Gq}d#DVKaS)v\bD]T5X:tXy2J\u0005\u0011PHrZ tAy.n\u0002UB|\u0003y.T\u0006T4k9\u0015@\f7}9\u001cbP\r]:o\u0005n4)\u0016Lb_%Q0\\de\u0011L\u000ekVV\u001am.JdI\u0013x\u0015V\u0002\n\u000e\\\nh=N5,\u0002MQ\u000e)+kV@\u000f!v\u0007\u0016\\\bHm\u0016\u0017TU$-\n\u0010=\bv}\nUWGtx\u0006-\u0003\f0pVP\u0000\b\"{k",
         "|k\u0014Y\u001f%-v\u0003K|%ql\u0017s\u001d=mV\u001fu\u001b<|n\u00159\u0017,*xI^L?khxB\u0001{\u007fj\u0014\u0002\u001d|\u0016",
         "*(,BD'e*'L5'v*)\u001bY\u0015!mrF\fB`+s\u0015U. 7t|",
         "8\u000bOQ67+\u001e\u00116#\u007f{\u0011]\u000e\u0003\u0019\u001e\u0017xO\u0016\u001e\u0013,Oqy\u0017-\f^\u000e\u0019\t(BOU~j\u0019(\u0019x<:%.\u001fm6\u0018\t8jh\u001ah.\u001cI\u000f\u001c\u0018\b\u0001]V',\bKyY\u007f\r\u0013\u0015Opx:(\u000fM\u0007\u0019\n+\u0002BQ\u0017=,\rifz\u0003,\u001dlQx\u000f.\u0015 M;i>\u0013L\r'nW\b]\f/3;HA\u000bF(*IIV*h6N \u000f+<l\u001fN\u000f$7fs\u001e\u000f>5j\u000e\u001d\u000b,>W",
         "\r\u0018\u001aaw\u0017O\u001c\u0001!\u000f\u000b[\u000f\u0019{c9\u000fNB#3nM\u000eCuo\u0002\r\u0012D\u001c4\u0001I\t\u001b!`\u001eZ\u0016y",
         "dn<a|Vqi,3\u0016Ofh=mz}2,e1\u0016Qv.4jz\u0011j)]qk\u0010bt11w\u0017\u000bo 0\u007fJg/<7\u0016Qv.4jz\u0011j)]qk\u0010bt11w\u0017\u000bo 0\u007fJg/<7\u0016\u00142l;7k\u00176~0\n",
         "7\u0012]\u001b{\f)GH\u001e\u0018\u0004%Q3Ku@*\u001cT\u0010f\u0001:-\u0003Qq\u00071AQ\u001dv\u001eX\u001dBIc\u00154O\u000eNz|",
         "Z\btx\u0007T]\u001fyikKV\u001akd\u0007y\u0002^2;P.\u0002\u000bd8\u0007@\u0002\u0004o2k\u0017V\t0o\u0005\u0017Y\u0002:\u0003RCT]gmRL_W\u000bb\u0005Q@\nqe\u0012\\Qf",
         "2i^F\u001d\u0018,<KC~\u00070*0\u0016\u0013T/gWM\u0000\u0015?V\u0000\f\u0017\u00134:R@\u0010\n]",
         "Fb\u0011gb\u0013\td\u0017'\u001cV\u0018n\u001d\u001f%@\u0016'\u001cq%O\u001d-p",
         "E3USWS\u00077N\u0013/O\u0013$VIC}Ge\r\u0013\u0017*\u0005%\fGOFE9\u000b.TWD1VB\u0014KCXMS\u0015C\u001e4\rO\u0012*\u0005%\fGOFE9\u000b.",
         "VWW*ei\u0005QX\"Z3KE|x'1Z\f}\b7+*\u0014\u0007s6;\b\n}!\u001f8)\u0013X\u0002\u0013\u0013\u0006\u0002Dw\u00049,\u0003D&;(\\\u0015h\n8\u0015,\u0014w\u0016\u001d:Y+tqf&W\u0002~y\b:W\u0007\u0004pc'%\u000bd\u000b>\u0013_\u0013f\u0005'2#XHp9=\u0019&c\u0015\u001085\u001b{Hc;\bRU&c4\u0003X9s5)\u001d\u000b\u0004'*:\u0002i",
         "e(5T\u0001\u0000v=k3\u0014H&\u0015\u0011S3\u000bh\u001a5\t\u00115:\t`P#\u0000M2!\u000f\u0017^6;\u001d\u007f6>U\u001c\u0007O=TGlfPHTm\u001f\u001aT2\u00182\r1L\u001e\u001b2\n>t\u000b Am y\u0010Zo<fM5<t68I*(7=\u0003_4Un\u0002\u0003s->Q\u0014\u0001t5\"a\u0014ZH\f^c06\b\u0010Y\n+'\t\u0018\u0004fk;\u000eq\u001fwj3S\u001d_kmZ\rH\u001clm'\u000eL\u000egP",
         "I\u0013b\u001eLgU@1\u000e\"aH\u0002i\u0007NS\u001fE2Y\u001d\u0004^\u00033\tBh\u001e\u001f4`",
         "\u0015;\u0014J\u0003qL2\u001cBle\u001a,\u0018]\u0000WGkB\u0002lb\u001a-\u0018D\u0014j\u000f,\u0018:\u000fg\u0011:\u0002ZWl\u0007ax",
         "> phqB-5.\u000fd\n}(\"VA\u001a\u0015c\u007filW`!rVnz+:@HpJ\u0013\u001e\\pBm\t\u001a^`\\Wa\u0000^IAj):&^E\u001e\u000bgF~[G-\u0015Mf;w(\u001dD>Czjh{7`C-daud\u001ck\u0014{Hkz iyF]{h:db=j\u001e#\u001ft|\u001c88s4`\u001bQ#b5hF=c~2\u0001],bvom\u001d0e\u001f6lIj4q6cB`X&bn\u001d=6&me\u0017Qb{a{I;=gh}&",
         "v!gwK^4%|73B 6dm_ptw?4\t'67>cSKv+9\n\bH20f7\\W!/\u0004",
         "\u001c7\u001dT\rV\u000f\"C3\u0018\u001e_p#L@P\r=\u0010sG\u007fN*3^CV(*BH\u0007{H\u0013\u001dq&]\u0010.\u0000XGh(0Nq\f\u000eL71\u000f\u0018OH(Ob\u0013]\u001e\nK\u000b\u0017\\-/Bz\u000fq*\b4\f\u0014W\u000e6(M\u001fv\u0018\u00119LAJN \u001do'c\u0014,0S:Q\u0013\u0015r\n\u0010]H#\u001c\n\u001fVBOL\n\u0005TN2O\u000e\u0017_s",
         "@l\u0006L~u\\?U\\\u0010sA}\rU|A\u0016:V\u000b \u0016W|W[pz\u0017`P2",
         ">T=\u0007G3+S-U-*<R<\u000bA\u0018h\u0016eP-4,\u00145\fAt0\u0013\\\u0003W.:D \u0016P>h.",
         "J10\u0005\r<A7(\u00023>Kw&\u0018H)&0&\r\b(H0)\u0006\u0002D\u001fd$Y_*\u001fk/S3",
         "{\u0019\n\u001c\u0013\u0012#\u0012\u001cGi\u0017u\u0002\f\u0011\u0005%\"@UGUr|\u000e]HR\u0010}\u000f\u000eGi\u0010u\u0003\f\b\u0011\u0018`\u0002\fv\u0007\u0012}CPN\u0010\u001c \u0006l\u0012\u0000\u001f{AW\u001f\u0012\u000by~",
         "]\u0016SK.iN\u0003\r,;!\u001e\u0007|WePo\u000fre,FM\u0013^\u001c\u001blM2lV\u0015rl\u0012XH9<\u007f,eV\u001bj\f_\u0003m;PU\f{\u0017\u0005Uo\u0013X\u0013\u000fiO\u000eNc&0\u0002*\u0006S\u0017qI\u0014|g\u00111i\u0016Cb&cX\u000b^b\u001cIq\"`N\u0010<N6\fO,\\h^<W#7[\u000eP\u0017?02\u0015A\u00167m^U]\u0011^vOTUL26SS<\u00153b\t\u0002R\u0015<i\u0003n\u0005A16^\u0000\u0005N:<2P\u0005T80OS\u0001F3\r",
         "%Lt%\u0011y\"I~qzn%Krz\u0016\\s\u000f(&C\u000b3J(t\u001agsV/\u001d\u0001vr^rqAju7i`@b([)|G\u000b'Msv\u0010w2Jc$z",
         ":\u0006Zl\u0003Mx\u0002\n+2N(O)w\u0003a[><C_iE>#mH\u0016\\\u0012#uneB\b_ yVJ\f\u0017T\u000fib-9ZPv<]^@]K{,\u001fhH\u0014\\Z5Ho\u0012Y*:!\u0002Yt\bXwUGo96H[V{\tVzs\u0017|S]Prut\u0018\u001bz\nE{][\u0011\u000bFkX\u000b\u007f\u000bI`Rg,\f@e\u001b\rc\u000eEic",
         "\nDC>?\u001e\u0001B[9\u0001\u001c\u000b\u0002U#z\u000b,\rD4zf_\u0011Wbm\b_\u001e\\h\u0001_\u000b\u0013\u00035o_\u0004\u0018\tY",
         "d\u0014bSrZ+\u0016i]\u0003Z8\u0016g\nohlZ<R<?8Uh]dRiRi\u000b\u0003R.\f?\u0006qU+\u0006km",
         "+dbkC1mvgb;8~y\r=T\"mk0iK1r\t6iD'u4bvW8\u00172byA?*f}j^]",
         "o\\\u001fc\u0005j-XO$4i}\u0015NS\tF\u0011Gf$vT\u0015iHb\u000e3\u001aUnOO6\u0012yyp{2+fOZ}S=bZ&]U\u0014wK@lw#\u0001\u001cw\tPhT~%mp:wH \u007fk\bPKz}b!R{%EVhAEYQ}+A\u001b^WO\u0013RI&^bj\u0002[\u001e\ra>\u0002Np\rn5\b\"!Pbn\u0000^sMk`9",
         "z\u0000&M\u0004\u0004<\u0012#D|\r'\u000bI[\u0001R/\r%\u001b\u001dUF\u00164\u001a\u0015\b*V(\u001d|\u0013;W @\u0010S'PI",
         "W\u000e=\u0014^q\u0011\u001c8\u001d&f\u0012\u0019.y]`Q\n2\u0015\u001d|Vc)\u0004\u001ct\u000b\u000fi\u0018\u001b\u001d",
         "\u0015\u0014r/\u0016;\u001d\u0001s/h&\u001a\u0005o(\u0004\u0014NA7qTCN\u0014`t\u0004-N\u001bk~hz\u001a\u00164#\u0006z\u0015\u001d>OQ.\u0018Bc!Q!\u0013H\u000f$\u0005\u007f\u0005Hh\u007f\u0016>\u0015y",
         "\u0006\u0011\u0002TP\u001fD\u0015\u0019\u0014(\u0003P\u0006\u0001ND1\u0004GZ\u0015\u0019fF\u0007[@H\n\u0006\u001b\\)S\u001b\u0007\u0013\u0001E\u0013\u0007\u0000z\u001aT\u0012\u000f]\u0016ZH\u0015f",
         "\u001c\by\u0018nh\u0002]l\u001d\rs\u0017Z~Y\r\"\u0017YmLg}\u000bPk#",
         "?\u0016.o\\zp\u0014%a-zc\u0014+6AH4Sph\u001d\u001fu\u0015q8Ms5\tvQ",
         "JY\rK=\f\b]\u0016\u000bE\u0010\u001cN\u000eQ)\"H\u000fU\u000bzu\nOT_%\u0019JSS6|\u0018\u001e\t\u0002X|\u0017\u0015\u0003n",
         "u5>m]/:38-#p1\u0006:m_`JufmE,7vb\u007fN\u0011",
         "h\u00117SiU;K)W\u0004T.\u0005\u0019nUZP\u0014#rbPbJ,NeLLx\u001cKHK^GyCy\u000bNb\u001cRHWz@=QMzml<\u0015eM\u007f{}S=Ni{tqatIx\u0007\u0016_M=T$qn\\Er4wThXL\u0003Egcyl\"wxjlW>\u0011;wHH\u0000.?^}S'\u0013kAnLE\u0015kNxKxAt]g)~A{K`\u0014*^hT\u0002\u0012*Q~S?F5Ba1?\u0017.O|[p\u0015+C\u0004\f<B$VnC>G(.",
         "c_*B\u0017i,]!Lfi?]/\u001b\n[o\u001f~LW\f)\\u\u0015\u0006`i@r|",
         "%\u001e\f\u0001sA6\u000bRff\tf\b/$fi7\"3\u0004[Z14,\fd\u0018+\u0000X^Ce\u0014\t9\nA\u007f+9!'`]\u0007\u0019,^;x W\u00048X\\'\u001cR>[J\u0014V8\u000b<\u001cu!.(LE\u0007\f%]8e4)R?AA\u000f*\t^_\u007f\u000fX\u0011\u001d9Y2:_\u0017\\G\u0013\\cX:],[\u001e[>O'fZ\u000bl\u001e&\bZ\u0004g\u0014J\\\u0007\byJ \u0003\u001b\u0001\u007f%",
         "NFxP|.\fBc\u0010\u00042\u0018Q{Jh\u0000L\u0010 \u001d8W\u000eP!Dd;NL&-=:\u001a\u0016wC=5\u0011\u001c\u001b",
         "lfTnM9p5\u0007~#?mw_wO\r=;\u0005!#5zjTz_ }z\u0006\u0010",
         "c//olW,-$a\u001dW?-*6qehjqh\"2),p8}^i0wQ",
         "0C3bv]#Vm\u0005c\u0015sA-bzu\u0007~.G^C\u0002}\u0002?;`\u0005D5[w`3D\u001dZiS3g\u001e{:U\u0015Z\u0015OVB?\u0000\r}mV\u0011T8yx{?^%8|\u007f#\u0006gx<E\u0007\u0001\u0003}KA$\u0001\u0013A}S#^1kL}6ff@W\u0004`V'hhH\u0012i\\~{\u00036[0>g\u0004_@!?oY3\u0000=8\u0006B\"\u00015ej\u0002>\u0006\\;?A9\u0006!8;S2;fahC0Q9}aE_",
         "@-ujQ\u0012G(\u007f>:\u000bJ3k\u0005\u0000Y\u001di\u0013iU\u001fW4.=J\fHV"
      };
      g = var56;
      String[] var57 = new String[103];
      var57[1] = "java/lang/Double";
      var57[2] = "java/lang/Integer";
      var57[3] = "java/lang/Void";
      var57[5] = "java/lang/Float";
      var57[8] = "java/lang/Boolean";
      var57[17] = "java/lang/Long";
      h = var57;
      double[] var10000 = new double[4];
      long var36 = 4612811918334230528L;
      var10000[0] = 2.5;
      long var38 = 4616752568008179712L;
      var10000[1] = 4.5;
      long var40 = 4619567317775286272L;
      var10000[2] = 7.0;
      long var42 = 4621819117588971520L;
      var10000[3] = 10.0;
      m$$ukpEOwMdG8SUWZiccQAPqa2FRTDVS8gF27Y13cpyLdJVAru20Skt5aT9vwcPvzc6ikpNBcoI9ErAULyHv9e1b2t69XN9keWQ2 = var10000;
      var10000 = new double[]{MioType1133.m$$u4s7hBrwNHp1hVIORNXnUEV4b5SpQroMShSDLrhnxXDgY7cMWT0wcK3ULPAopNuwtskPQEBWPcDy1qNjdiykylvzGBlJ9jZR2, 0.0, 0.0};
      long var44 = 4611686018427387904L;
      var10000[1] = 2.0;
      long var46 = 4616189618054758400L;
      var10000[2] = 4.0;
      m$$W55TWi4zI0PBRolN4dNNcUqiKWJC6fRHm24xgcEqPRS7M41bXpSop7hoB3LwR69QaNA5L7hATGBJVRxf9vyHiFrZR1jgFXu8L = var10000;
      var10000 = new double[2];
      long var48 = 4617315517961601024L;
      var10000[0] = 5.0;
      long var50 = 4621256167635550208L;
      var10000[1] = 9.0;
      m$$pzNZXwgOONYB4Y1PUXxO2VhqapvRVeqDciERdZoMVZHUEH0OkulIrEehcMo9ub2wXsVVCnEMwd0JlMR4Bo9SX4CZv8utmMmza = var10000;
   }
}
