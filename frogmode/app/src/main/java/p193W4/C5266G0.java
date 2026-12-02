package p193W4;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p041E6.C0911j;
import p041E6.C0913l;
import p041E6.C0914m;
import p050F6.AbstractC1124F;
import p050F6.AbstractC1125G;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p050F6.AbstractC1149r;
import p050F6.AbstractC1154w;
import p050F6.C1157z;
import p058G5.AbstractC1302e;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p195W6.C5455v;
import p195W6.C5456w;
import p195W6.C5457x;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p304j$.time.Instant;
import p304j$.time.LocalDate;
import p304j$.time.chrono.ChronoLocalDate;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p423w7.C11862s;
import p442z0.AbstractC12295c;

/* renamed from: W4.G0 */
/* loaded from: classes3.dex */
public final class C5266G0 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public C5455v f21258A;

    /* renamed from: B */
    public C5456w f21259B;

    /* renamed from: C */
    public Iterator f21260C;

    /* renamed from: D */
    public C5387p2 f21261D;

    /* renamed from: E */
    public boolean f21262E;

    /* renamed from: F */
    public long f21263F;

    /* renamed from: G */
    public int f21264G;

    /* renamed from: H */
    public int f21265H;

    /* renamed from: I */
    public final /* synthetic */ Context f21266I;

    /* renamed from: J */
    public final /* synthetic */ List f21267J;

    /* renamed from: K */
    public final /* synthetic */ boolean f21268K;

    /* renamed from: L */
    public final /* synthetic */ C5307U0 f21269L;

    /* renamed from: q */
    public InterfaceC10723a f21270q;

    /* renamed from: r */
    public Object f21271r;

    /* renamed from: s */
    public Object f21272s;

    /* renamed from: t */
    public Object f21273t;

    /* renamed from: u */
    public Object f21274u;

    /* renamed from: v */
    public Object f21275v;

    /* renamed from: w */
    public List f21276w;

    /* renamed from: x */
    public LocalDate f21277x;

    /* renamed from: y */
    public C5457x f21278y;

    /* renamed from: z */
    public C5455v f21279z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5266G0(Context context, List list, boolean z8, C5307U0 c5307u0, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21266I = context;
        this.f21267J = list;
        this.f21268K = z8;
        this.f21269L = c5307u0;
    }

    /* renamed from: s */
    public static final void m8776s(SharedPreferences sharedPreferences, C5319Y0 c5319y0) {
        C10725c c10725c = C5269H0.f21286a;
        C5269H0.f21289d = c5319y0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        C11862s c11862s = C5269H0.f21287b;
        c11862s.getClass();
        edit.putString("snapshot", c11862s.m19039c(C5319Y0.Companion.serializer(), c5319y0)).apply();
    }

    /* renamed from: t */
    public static final C5319Y0 m8777t(C5457x c5457x, C5455v c5455v, C5455v c5455v2, List list, List list2, C5456w c5456w, Map map) {
        long currentTimeMillis = System.currentTimeMillis();
        Iterable iterable = (Iterable) c5457x.f22113m;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (hashSet.add(((C5318Y) obj).m8811c())) {
                arrayList.add(obj);
            }
        }
        return new C5319Y0(currentTimeMillis, AbstractC1147p.m2324j1(arrayList, new C5340e(2)), c5455v.f22111m, c5455v2.f22111m, list, list2.size() - c5455v.f22111m, c5456w.f22112m, AbstractC1125G.m2233l0(map));
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5266G0) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5266G0(this.f21266I, this.f21267J, this.f21268K, this.f21269L, interfaceC2717d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(36:70|71|72|73|75|76|77|78|79|(3:80|81|(8:83|84|85|86|87|88|(2:90|91)(1:93)|92)(1:122))|123|124|125|126|(5:128|129|130|(2:132|133)(1:135)|134)|141|142|143|144|145|146|147|148|149|150|151|152|153|154|156|157|158|159|160|161|(1:164)(6:163|12|13|14|15|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(37:70|71|72|73|75|76|77|78|79|(3:80|81|(8:83|84|85|86|87|88|(2:90|91)(1:93)|92)(1:122))|123|124|125|126|(5:128|129|130|(2:132|133)(1:135)|134)|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|(1:164)(6:163|12|13|14|15|(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(38:69|70|71|72|73|75|76|77|78|79|(3:80|81|(8:83|84|85|86|87|88|(2:90|91)(1:93)|92)(1:122))|123|124|125|126|(5:128|129|130|(2:132|133)(1:135)|134)|141|142|143|144|145|146|147|148|149|150|151|152|153|154|155|156|157|158|159|160|161|(1:164)(6:163|12|13|14|15|(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x07ee, code lost:
    
        r33 = r0;
        r15.f22112m = ((p193W4.C5383o2) r0).f21895m;
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x07ff, code lost:
    
        r22 = r3;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0803, code lost:
    
        r7.edit().putLong(r3, r15.f22112m).apply();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x080b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x080c, code lost:
    
        r3 = r15;
        r15 = r7;
        r7 = r8;
        r8 = r11;
        r11 = r3;
        r6 = r9;
        r9 = r12;
        r12 = r18;
        r3 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x081d, code lost:
    
        r33 = r0;
        r16 = r2;
        r22 = r3;
        r3 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x074f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0750, code lost:
    
        r2 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0752, code lost:
    
        r18 = r13;
        r13 = r5;
        r5 = r11;
        r11 = r22;
        r9 = r7;
        r7 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0759, code lost:
    
        r15 = r12;
        r12 = r10;
        r10 = r16;
        r18 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x075f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0760, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0765, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0766, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0770, code lost:
    
        r2 = r18;
        r11 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0763, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x076a, code lost:
    
        r11 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x076d, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x076e, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x0769, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:0x0779, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x077a, code lost:
    
        r16 = r2;
        r28 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:189:0x0775, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x0776, code lost:
    
        r28 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x07a5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x07a6, code lost:
    
        r8 = r16;
        r9 = r22;
        r10 = r25;
        r12 = r26;
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x079a, code lost:
    
        r2 = r18;
        r11 = r9;
        r18 = r13;
        r13 = r5;
        r9 = r7;
        r7 = r15;
        r5 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x078f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0790, code lost:
    
        r8 = r16;
        r9 = r22;
        r10 = r25;
        r12 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0798, code lost:
    
        r16 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:203:0x07b9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x07ba, code lost:
    
        r8 = r16;
        r9 = r22;
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:205:0x07b1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x07b2, code lost:
    
        r8 = r16;
        r9 = r22;
        r10 = r25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:208:0x07c9, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x07ca, code lost:
    
        r28 = r11;
        r8 = r16;
        r9 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x07c1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x07c2, code lost:
    
        r28 = r11;
        r8 = r16;
        r9 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x07d1, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x07d2, code lost:
    
        r16 = r2;
        r28 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x07db, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x07dc, code lost:
    
        r16 = r2;
        r28 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x07ee A[Catch: all -> 0x0819, TRY_LEAVE, TryCatch #34 {all -> 0x0819, blocks: (B:99:0x07e1, B:101:0x07ee), top: B:98:0x07e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0681 A[EDGE_INSN: B:122:0x0681->B:123:0x0681 BREAK  A[LOOP:0: B:80:0x062b->B:92:0x064e], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x072b  */
    /* JADX WARN: Removed duplicated region for block: B:164:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x087b A[Catch: all -> 0x085a, TRY_ENTER, TryCatch #36 {all -> 0x085a, blocks: (B:64:0x05dd, B:19:0x087b, B:21:0x0886, B:22:0x088d), top: B:63:0x05dd }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0255 A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x028a A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x02bc A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x02eb A[Catch: all -> 0x0124, TRY_ENTER, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0312 A[EDGE_INSN: B:287:0x0312->B:288:0x0312 BREAK  A[LOOP:5: B:279:0x02e3->B:285:0x0308], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0329 A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x038a A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x039f A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x08d2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:386:0x08de A[Catch: all -> 0x0124, TRY_ENTER, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:388:0x035c A[Catch: all -> 0x0124, TryCatch #2 {all -> 0x0124, blocks: (B:245:0x011a, B:247:0x0241, B:248:0x024f, B:250:0x0255, B:254:0x026d, B:257:0x0275, B:259:0x028a, B:261:0x029f, B:266:0x02a7, B:267:0x02b6, B:269:0x02bc, B:272:0x02cf, B:277:0x02d3, B:281:0x02eb, B:285:0x0308, B:288:0x0312, B:289:0x0323, B:291:0x0329, B:293:0x0341, B:295:0x0348, B:301:0x034e, B:305:0x038a, B:306:0x0399, B:308:0x039f, B:309:0x03aa, B:311:0x03b0, B:313:0x03d0, B:315:0x03e0, B:317:0x03f9, B:322:0x0401, B:324:0x040f, B:326:0x0425, B:331:0x042b, B:333:0x0437, B:335:0x044d, B:340:0x0453, B:341:0x046d, B:343:0x0476, B:345:0x049a, B:347:0x04a8, B:349:0x04d1, B:354:0x04db, B:356:0x04fc, B:359:0x050d, B:364:0x0511, B:365:0x0543, B:367:0x0549, B:370:0x055a, B:375:0x055e, B:377:0x0577, B:378:0x057e, B:386:0x08de, B:387:0x08e5, B:388:0x035c, B:389:0x0369, B:391:0x036f, B:399:0x016a, B:400:0x0186, B:402:0x018c, B:404:0x019c, B:410:0x01c1, B:411:0x01c7, B:412:0x01f3, B:413:0x01f4, B:419:0x020a, B:423:0x0214, B:426:0x0220), top: B:2:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0897 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x059a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0635  */
    /* JADX WARN: Type inference failed for: r11v51, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r11v61, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r13v36, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r15v30, types: [q7.a] */
    /* JADX WARN: Type inference failed for: r18v15, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r18v19, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v36, types: [W4.p2[], java.lang.Object[]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x0848 -> B:13:0x0741). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x072b -> B:12:0x0737). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10725c c10725c;
        int i8;
        C10725c c10725c2;
        Context context;
        C10725c c10725c3;
        List<C5379n2> list;
        InterfaceC5044e interfaceC5044e;
        boolean z8;
        C5319Y0 m8786c;
        long currentTimeMillis;
        char c6;
        List m2323i1;
        SharedPreferences sharedPreferences;
        Object m13230k;
        C5319Y0 c5319y0;
        C10725c c10725c4;
        Iterator it;
        ArrayList arrayList;
        int size;
        int i9;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size2;
        int i10;
        String str;
        InterfaceC5044e interfaceC5044e2;
        Iterator it2;
        Iterator it3;
        Long l8;
        LocalDate minusDays;
        C5455v c5455v;
        C5456w c5456w;
        List list2;
        List list3;
        LinkedHashMap linkedHashMap;
        C5455v c5455v2;
        C5456w c5456w2;
        C10725c c10725c5;
        SharedPreferences sharedPreferences2;
        C5457x c5457x;
        int i11;
        List list4;
        List list5;
        C5455v c5455v3;
        C5319Y0 c5319y02;
        C10725c c10725c6;
        InterfaceC5044e interfaceC5044e3;
        LinkedHashMap linkedHashMap2;
        C5457x c5457x2;
        Iterator it4;
        C5455v c5455v4;
        SharedPreferences sharedPreferences3;
        boolean m12340O0;
        List list6;
        String str2;
        LinkedHashMap linkedHashMap3;
        C5456w c5456w3;
        Iterator it5;
        C5455v c5455v5;
        C5319Y0 c5319y03;
        LocalDate localDate;
        EnumC2975a enumC2975a;
        Exception e3;
        C10725c c10725c7;
        Exception exc;
        EnumC2975a enumC2975a2;
        String str3;
        int i12;
        EnumC2975a enumC2975a3;
        LinkedHashMap linkedHashMap4;
        C5456w c5456w4;
        List list7;
        List list8;
        C5455v c5455v6;
        C5457x c5457x3;
        InterfaceC5044e interfaceC5044e4;
        C5387p2 c5387p2;
        C5455v c5455v7;
        C5455v c5455v8;
        Iterator it6;
        boolean hasNext;
        Iterator it7;
        String str4;
        List list9;
        int size3;
        C5456w c5456w5;
        int i13;
        int i14;
        C5319Y0 m8777t;
        EnumC2975a enumC2975a4;
        LinkedHashMap linkedHashMap5;
        C10725c c10725c8;
        List list10;
        int i15;
        C5455v c5455v9;
        List list11;
        List list12;
        SharedPreferences sharedPreferences4;
        LinkedHashMap linkedHashMap6;
        C5266G0 c5266g0 = this;
        EnumC2975a enumC2975a5 = EnumC2975a.f10724m;
        int i16 = c5266g0.f21265H;
        String str5 = "retryAt";
        try {
            if (i16 == 0) {
                i8 = 3;
                AbstractC4759u.m7881Y(obj);
                c10725c2 = C5269H0.f21286a;
                c5266g0.f21270q = c10725c2;
                context = c5266g0.f21266I;
                c5266g0.f21271r = context;
                List list13 = c5266g0.f21267J;
                c5266g0.f21272s = list13;
                C5307U0 c5307u0 = c5266g0.f21269L;
                c5266g0.f21273t = c5307u0;
                boolean z9 = c5266g0.f21268K;
                c5266g0.f21262E = z9;
                c5266g0.f21265H = 1;
                if (c10725c2.m17199d(c5266g0) != enumC2975a5) {
                    c10725c3 = c10725c2;
                    list = list13;
                    interfaceC5044e = c5307u0;
                    z8 = z9;
                }
                return enumC2975a5;
            }
            if (i16 == 1) {
                i8 = 3;
                z8 = c5266g0.f21262E;
                InterfaceC5044e interfaceC5044e5 = (InterfaceC5044e) c5266g0.f21273t;
                List list14 = (List) c5266g0.f21272s;
                context = (Context) c5266g0.f21271r;
                ?? r11 = c5266g0.f21270q;
                AbstractC4759u.m7881Y(obj);
                interfaceC5044e = interfaceC5044e5;
                list = list14;
                c10725c3 = r11;
            } else if (i16 != 2) {
                if (i16 == 3) {
                    int i17 = c5266g0.f21264G;
                    C5387p2 c5387p22 = c5266g0.f21261D;
                    Iterator it8 = c5266g0.f21260C;
                    c5456w = c5266g0.f21259B;
                    c5455v9 = c5266g0.f21258A;
                    c5455v = c5266g0.f21279z;
                    C5457x c5457x4 = c5266g0.f21278y;
                    LocalDate localDate2 = c5266g0.f21277x;
                    list11 = c5266g0.f21276w;
                    ?? r18 = (Map) c5266g0.f21275v;
                    list12 = (List) c5266g0.f21274u;
                    sharedPreferences4 = (SharedPreferences) c5266g0.f21273t;
                    C5319Y0 c5319y04 = (C5319Y0) c5266g0.f21272s;
                    InterfaceC5044e interfaceC5044e6 = (InterfaceC5044e) c5266g0.f21271r;
                    ?? r13 = c5266g0.f21270q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        enumC2975a3 = enumC2975a5;
                        c10725c5 = r13;
                        linkedHashMap4 = r18;
                        c5387p2 = c5387p22;
                        i12 = i17;
                        localDate = localDate2;
                        interfaceC5044e4 = interfaceC5044e6;
                        c5456w4 = c5456w;
                        list8 = list12;
                        it5 = it8;
                        str2 = "retryAt";
                        c5319y03 = c5319y04;
                        list7 = list11;
                        c5455v5 = c5455v;
                        c5457x3 = c5457x4;
                        c5455v6 = c5455v9;
                        sharedPreferences2 = sharedPreferences4;
                        c5455v5.f22111m++;
                        C10725c c10725c9 = C5269H0.f21286a;
                        c5455v7 = c5455v5;
                        c5455v8 = c5455v6;
                        String m8784a = C5269H0.m8784a(98304L, c5387p2.f21902b);
                        Instant now = Instant.now();
                        AbstractC5444k.m9027g(now, "now(...)");
                        ArrayList m8803c = AbstractC5275J0.m8803c(c5387p2, m8784a, now);
                        Iterable iterable = (Iterable) c5457x3.f22113m;
                        ArrayList arrayList4 = new ArrayList();
                        it6 = iterable.iterator();
                        while (true) {
                            hasNext = it6.hasNext();
                            it7 = it6;
                            str4 = c5387p2.f21902b;
                            if (hasNext) {
                            }
                            list8 = r25;
                            it6 = it7;
                            list7 = list6;
                        }
                        list9 = list8;
                        list6 = list7;
                        ArrayList arrayList5 = new ArrayList();
                        size3 = m8803c.size();
                        c5456w5 = c5456w4;
                        i13 = 0;
                        while (i13 < size3) {
                        }
                        c5457x3.f22113m = AbstractC1147p.m2317c1(arrayList4, arrayList5);
                        linkedHashMap4.put(str4, new Long(System.currentTimeMillis()));
                        int i18 = i12 + 1;
                        c5455v5 = c5455v7;
                        list8 = list9;
                        c5456w4 = c5456w5;
                        m8777t = m8777t(c5457x3, c5455v5, c5455v8, list8, list6, c5456w4, linkedHashMap4);
                        m8776s(sharedPreferences2, m8777t);
                        c5266g0.f21270q = c10725c5;
                        c5266g0.f21271r = interfaceC5044e4;
                        c5266g0.f21272s = c5319y03;
                        c5266g0.f21273t = sharedPreferences2;
                        c5266g0.f21274u = list8;
                        c5266g0.f21275v = linkedHashMap4;
                        c5266g0.f21276w = list6;
                        c5266g0.f21277x = localDate;
                        c5266g0.f21278y = c5457x3;
                        c5266g0.f21279z = c5455v5;
                        c5266g0.f21258A = c5455v8;
                        c5266g0.f21259B = c5456w4;
                        c5266g0.f21260C = it5;
                        c5266g0.f21261D = c5387p2;
                        i14 = i18;
                        c5266g0.f21264G = i14;
                        C5387p2 c5387p23 = c5387p2;
                        c5266g0.f21265H = 4;
                        enumC2975a4 = enumC2975a3;
                        if (interfaceC5044e4.mo3i(m8777t, c5266g0) != enumC2975a4) {
                        }
                    } catch (Throwable th) {
                        th = th;
                        i11 = i17;
                        c5457x = c5457x4;
                        c10725c5 = r13;
                        linkedHashMap6 = r18;
                    }
                } else {
                    if (i16 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i19 = c5266g0.f21264G;
                    C5387p2 c5387p24 = c5266g0.f21261D;
                    Iterator it9 = c5266g0.f21260C;
                    c5456w = c5266g0.f21259B;
                    c5455v9 = c5266g0.f21258A;
                    c5455v = c5266g0.f21279z;
                    c5457x2 = c5266g0.f21278y;
                    localDate = c5266g0.f21277x;
                    list11 = c5266g0.f21276w;
                    ?? r182 = (Map) c5266g0.f21275v;
                    list12 = (List) c5266g0.f21274u;
                    sharedPreferences4 = (SharedPreferences) c5266g0.f21273t;
                    C5319Y0 c5319y05 = (C5319Y0) c5266g0.f21272s;
                    InterfaceC5044e interfaceC5044e7 = (InterfaceC5044e) c5266g0.f21271r;
                    ?? r112 = c5266g0.f21270q;
                    try {
                        try {
                            AbstractC4759u.m7881Y(obj);
                            enumC2975a4 = enumC2975a5;
                            minusDays = localDate;
                            i11 = i19;
                            c5455v4 = c5455v;
                            c10725c5 = r112;
                            it4 = it9;
                            c5455v3 = c5455v9;
                            list6 = list11;
                            linkedHashMap2 = r182;
                            list4 = list12;
                            sharedPreferences3 = sharedPreferences4;
                            c5319y03 = c5319y05;
                            interfaceC5044e3 = interfaceC5044e7;
                            str2 = "retryAt";
                        } catch (Exception e8) {
                            e3 = e8;
                            enumC2975a = enumC2975a5;
                            i11 = i19;
                            c10725c5 = r112;
                            c5455v3 = c5455v9;
                            list6 = list11;
                            list4 = list12;
                            c5319y03 = c5319y05;
                            str2 = "retryAt";
                            c5456w3 = c5456w;
                            c5455v5 = c5455v;
                            it5 = it9;
                            sharedPreferences3 = sharedPreferences4;
                            interfaceC5044e3 = interfaceC5044e7;
                            linkedHashMap3 = r182;
                            try {
                                AbstractC1302e.m2715Y(e3);
                                c5455v3.f22111m++;
                                if (e3 instanceof C5383o2) {
                                }
                                AbstractC12295c.m19530g(Log.w("MangaSchedule", c5387p24.f21901a + ": " + exc.getMessage()));
                                c5266g0 = this;
                                minusDays = localDate;
                                c5319y02 = c5319y03;
                                c5455v4 = c5455v5;
                                it4 = it5;
                                c5456w = c5456w3;
                                linkedHashMap2 = linkedHashMap3;
                                c10725c6 = c10725c7;
                                list5 = list6;
                                str5 = str3;
                                enumC2975a5 = enumC2975a2;
                                if (it4.hasNext()) {
                                }
                                i15 = i11;
                                if (i15 != 0) {
                                }
                                list10 = list5;
                                try {
                                    m8786c = m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2);
                                    m8776s(sharedPreferences3, m8786c);
                                    if (i15 > 0) {
                                    }
                                    c10725c8 = c10725c6;
                                    c10725c8.m17201f(null);
                                    return m8786c;
                                } catch (Throwable th2) {
                                    th = th2;
                                    c10725c5 = c10725c6;
                                    c5457x = c5457x2;
                                    c5455v2 = c5455v3;
                                    list2 = list4;
                                    c5456w2 = c5456w;
                                    linkedHashMap = linkedHashMap2;
                                    i11 = i15;
                                    sharedPreferences2 = sharedPreferences3;
                                    c5455v = c5455v4;
                                    list3 = list10;
                                    if (i11 > 0) {
                                    }
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                c10725c7 = c10725c5;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i11 = i19;
                            c5457x = c5457x2;
                            c10725c5 = r112;
                            linkedHashMap6 = r182;
                        }
                        C10725c c10725c10 = c10725c5;
                        enumC2975a5 = enumC2975a4;
                        c5319y02 = c5319y03;
                        c10725c6 = c10725c10;
                        str5 = str2;
                        list5 = list6;
                        if (it4.hasNext()) {
                            try {
                                str2 = str5;
                                C5387p2 c5387p25 = (C5387p2) it4.next();
                                EnumC2975a enumC2975a6 = enumC2975a5;
                                Iterator it10 = it4;
                                if (c5456w.f22112m <= System.currentTimeMillis()) {
                                    try {
                                        try {
                                            c5266g0.f21270q = c10725c6;
                                            c5266g0.f21271r = interfaceC5044e3;
                                            c5266g0.f21272s = c5319y02;
                                            c5266g0.f21273t = sharedPreferences3;
                                            c5266g0.f21274u = list4;
                                            c5266g0.f21275v = linkedHashMap2;
                                            c5266g0.f21276w = list5;
                                            c5266g0.f21277x = minusDays;
                                            c5266g0.f21278y = c5457x2;
                                            c5266g0.f21279z = c5455v4;
                                            c5266g0.f21258A = c5455v3;
                                            c5266g0.f21259B = c5456w;
                                            c5266g0.f21260C = it10;
                                            c5266g0.f21261D = c5387p25;
                                            c5266g0.f21264G = i11;
                                            c5266g0.f21265H = 3;
                                            if (AbstractC7635F.m13231l(1250L, c5266g0) == enumC2975a6) {
                                                return enumC2975a6;
                                            }
                                            C10725c c10725c11 = c10725c6;
                                            c5319y03 = c5319y02;
                                            c5387p2 = c5387p25;
                                            c5455v5 = c5455v4;
                                            list8 = list4;
                                            c5456w4 = c5456w;
                                            it5 = it10;
                                            c10725c5 = c10725c11;
                                            localDate = minusDays;
                                            enumC2975a3 = enumC2975a6;
                                            interfaceC5044e4 = interfaceC5044e3;
                                            linkedHashMap4 = linkedHashMap2;
                                            sharedPreferences2 = sharedPreferences3;
                                            c5457x3 = c5457x2;
                                            c5455v6 = c5455v3;
                                            list7 = list5;
                                            i12 = i15;
                                            try {
                                                try {
                                                    try {
                                                        c5455v5.f22111m++;
                                                        C10725c c10725c92 = C5269H0.f21286a;
                                                        c5455v7 = c5455v5;
                                                        c5455v8 = c5455v6;
                                                        String m8784a2 = C5269H0.m8784a(98304L, c5387p2.f21902b);
                                                        Instant now2 = Instant.now();
                                                        AbstractC5444k.m9027g(now2, "now(...)");
                                                        ArrayList m8803c2 = AbstractC5275J0.m8803c(c5387p2, m8784a2, now2);
                                                        Iterable iterable2 = (Iterable) c5457x3.f22113m;
                                                        ArrayList arrayList42 = new ArrayList();
                                                        it6 = iterable2.iterator();
                                                        while (true) {
                                                            hasNext = it6.hasNext();
                                                            it7 = it6;
                                                            str4 = c5387p2.f21902b;
                                                            if (hasNext) {
                                                                break;
                                                            }
                                                            List list15 = list8;
                                                            try {
                                                            } catch (Exception e9) {
                                                                e3 = e9;
                                                                list6 = list7;
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                list6 = list7;
                                                            }
                                                            Object next = it7.next();
                                                            list6 = list7;
                                                            try {
                                                            } catch (Exception e10) {
                                                                e3 = e10;
                                                                c5387p24 = c5387p2;
                                                                c5457x2 = c5457x3;
                                                                sharedPreferences3 = sharedPreferences2;
                                                                c5455v5 = c5455v7;
                                                                enumC2975a = enumC2975a3;
                                                                c5455v3 = c5455v8;
                                                                c5456w3 = c5456w4;
                                                                linkedHashMap5 = linkedHashMap4;
                                                                list4 = list15;
                                                                interfaceC5044e3 = interfaceC5044e4;
                                                                i11 = i12;
                                                                linkedHashMap3 = linkedHashMap5;
                                                                AbstractC1302e.m2715Y(e3);
                                                                c5455v3.f22111m++;
                                                                if (e3 instanceof C5383o2) {
                                                                }
                                                                AbstractC12295c.m19530g(Log.w("MangaSchedule", c5387p24.f21901a + ": " + exc.getMessage()));
                                                                c5266g0 = this;
                                                                minusDays = localDate;
                                                                c5319y02 = c5319y03;
                                                                c5455v4 = c5455v5;
                                                                it4 = it5;
                                                                c5456w = c5456w3;
                                                                linkedHashMap2 = linkedHashMap3;
                                                                c10725c6 = c10725c7;
                                                                list5 = list6;
                                                                str5 = str3;
                                                                enumC2975a5 = enumC2975a2;
                                                                if (it4.hasNext()) {
                                                                }
                                                                i15 = i11;
                                                                if (i15 != 0) {
                                                                }
                                                                list10 = list5;
                                                                m8786c = m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2);
                                                                m8776s(sharedPreferences3, m8786c);
                                                                if (i15 > 0) {
                                                                }
                                                                c10725c8 = c10725c6;
                                                                c10725c8.m17201f(null);
                                                                return m8786c;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                i11 = i12;
                                                                c5457x = c5457x3;
                                                                c5456w2 = c5456w4;
                                                                linkedHashMap = linkedHashMap4;
                                                                c5455v = c5455v7;
                                                                c5455v2 = c5455v8;
                                                                list2 = list15;
                                                                list3 = list6;
                                                                if (i11 > 0) {
                                                                }
                                                                throw th;
                                                            }
                                                            if (!AbstractC5444k.m9023c(((C5318Y) next).m8812d(), str4)) {
                                                                arrayList42.add(next);
                                                            }
                                                            list8 = list15;
                                                            it6 = it7;
                                                            list7 = list6;
                                                        }
                                                        list9 = list8;
                                                        list6 = list7;
                                                        ArrayList arrayList52 = new ArrayList();
                                                        size3 = m8803c2.size();
                                                        c5456w5 = c5456w4;
                                                        i13 = 0;
                                                        while (i13 < size3) {
                                                            int i20 = size3;
                                                            try {
                                                            } catch (Exception e11) {
                                                                e3 = e11;
                                                                c5387p24 = c5387p2;
                                                                c5457x2 = c5457x3;
                                                                sharedPreferences3 = sharedPreferences2;
                                                                c5455v5 = c5455v7;
                                                                enumC2975a = enumC2975a3;
                                                                c5455v3 = c5455v8;
                                                                list4 = list9;
                                                                c5456w3 = c5456w5;
                                                                linkedHashMap5 = linkedHashMap4;
                                                                interfaceC5044e3 = interfaceC5044e4;
                                                                i11 = i12;
                                                                linkedHashMap3 = linkedHashMap5;
                                                                AbstractC1302e.m2715Y(e3);
                                                                c5455v3.f22111m++;
                                                                if (e3 instanceof C5383o2) {
                                                                }
                                                                AbstractC12295c.m19530g(Log.w("MangaSchedule", c5387p24.f21901a + ": " + exc.getMessage()));
                                                                c5266g0 = this;
                                                                minusDays = localDate;
                                                                c5319y02 = c5319y03;
                                                                c5455v4 = c5455v5;
                                                                it4 = it5;
                                                                c5456w = c5456w3;
                                                                linkedHashMap2 = linkedHashMap3;
                                                                c10725c6 = c10725c7;
                                                                list5 = list6;
                                                                str5 = str3;
                                                                enumC2975a5 = enumC2975a2;
                                                                if (it4.hasNext()) {
                                                                }
                                                                i15 = i11;
                                                                if (i15 != 0) {
                                                                }
                                                                list10 = list5;
                                                                m8786c = m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2);
                                                                m8776s(sharedPreferences3, m8786c);
                                                                if (i15 > 0) {
                                                                }
                                                                c10725c8 = c10725c6;
                                                                c10725c8.m17201f(null);
                                                                return m8786c;
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                i11 = i12;
                                                                c5457x = c5457x3;
                                                                linkedHashMap = linkedHashMap4;
                                                                c5455v = c5455v7;
                                                                c5455v2 = c5455v8;
                                                                list2 = list9;
                                                                c5456w2 = c5456w5;
                                                                list3 = list6;
                                                                if (i11 > 0) {
                                                                }
                                                                throw th;
                                                            }
                                                            Object obj2 = m8803c2.get(i13);
                                                            i13++;
                                                            ArrayList arrayList6 = m8803c2;
                                                            if (((C5318Y) obj2).m8810b().compareTo((ChronoLocalDate) localDate) >= 0) {
                                                                arrayList52.add(obj2);
                                                            }
                                                            size3 = i20;
                                                            m8803c2 = arrayList6;
                                                        }
                                                        c5457x3.f22113m = AbstractC1147p.m2317c1(arrayList42, arrayList52);
                                                        linkedHashMap4.put(str4, new Long(System.currentTimeMillis()));
                                                        int i182 = i12 + 1;
                                                        c5455v5 = c5455v7;
                                                        list8 = list9;
                                                        c5456w4 = c5456w5;
                                                        m8777t = m8777t(c5457x3, c5455v5, c5455v8, list8, list6, c5456w4, linkedHashMap4);
                                                        m8776s(sharedPreferences2, m8777t);
                                                        c5266g0.f21270q = c10725c5;
                                                        c5266g0.f21271r = interfaceC5044e4;
                                                        c5266g0.f21272s = c5319y03;
                                                        c5266g0.f21273t = sharedPreferences2;
                                                        c5266g0.f21274u = list8;
                                                        c5266g0.f21275v = linkedHashMap4;
                                                        c5266g0.f21276w = list6;
                                                        c5266g0.f21277x = localDate;
                                                        c5266g0.f21278y = c5457x3;
                                                        c5266g0.f21279z = c5455v5;
                                                        c5266g0.f21258A = c5455v8;
                                                        c5266g0.f21259B = c5456w4;
                                                        c5266g0.f21260C = it5;
                                                        c5266g0.f21261D = c5387p2;
                                                        c5266g0.f21264G = i14;
                                                        C5387p2 c5387p232 = c5387p2;
                                                        c5266g0.f21265H = 4;
                                                        enumC2975a4 = enumC2975a3;
                                                        if (interfaceC5044e4.mo3i(m8777t, c5266g0) != enumC2975a4) {
                                                            return enumC2975a4;
                                                        }
                                                        LinkedHashMap linkedHashMap7 = linkedHashMap4;
                                                        interfaceC5044e3 = interfaceC5044e4;
                                                        i11 = i14;
                                                        c5455v3 = c5455v8;
                                                        c5457x2 = c5457x3;
                                                        sharedPreferences3 = sharedPreferences2;
                                                        linkedHashMap2 = linkedHashMap7;
                                                        minusDays = localDate;
                                                        it4 = it5;
                                                        c5456w = c5456w4;
                                                        list4 = list8;
                                                        c5455v4 = c5455v5;
                                                        C10725c c10725c102 = c10725c5;
                                                        enumC2975a5 = enumC2975a4;
                                                        c5319y02 = c5319y03;
                                                        c10725c6 = c10725c102;
                                                        str5 = str2;
                                                        list5 = list6;
                                                        if (it4.hasNext()) {
                                                        }
                                                    } catch (Throwable th8) {
                                                        th = th8;
                                                        c5455v5 = c5455v7;
                                                        c5455v6 = c5455v8;
                                                        list8 = list9;
                                                        c5456w4 = c5456w5;
                                                        i11 = i12;
                                                        c5457x = c5457x3;
                                                        c5455v = c5455v5;
                                                        c5455v2 = c5455v6;
                                                        list2 = list8;
                                                        c5456w2 = c5456w4;
                                                        linkedHashMap = linkedHashMap4;
                                                        list3 = list6;
                                                        if (i11 > 0) {
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th9) {
                                                    th = th9;
                                                    c5457x = c5457x3;
                                                    c5455v = c5455v5;
                                                    c5455v2 = c5455v8;
                                                    list2 = list8;
                                                    i11 = i14;
                                                    c5456w2 = c5456w4;
                                                    linkedHashMap = linkedHashMap4;
                                                    list3 = list6;
                                                    if (i11 > 0) {
                                                    }
                                                    throw th;
                                                }
                                                i14 = i182;
                                            } catch (Throwable th10) {
                                                th = th10;
                                                list6 = list7;
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            i15 = i11;
                                            c10725c5 = c10725c6;
                                            c5457x = c5457x2;
                                            c5455v2 = c5455v3;
                                            list2 = list4;
                                            c5456w2 = c5456w;
                                            linkedHashMap = linkedHashMap2;
                                            i11 = i15;
                                            sharedPreferences2 = sharedPreferences3;
                                            c5455v = c5455v4;
                                            list3 = list5;
                                            if (i11 > 0) {
                                            }
                                            throw th;
                                        }
                                    } catch (Throwable th12) {
                                        th = th12;
                                        c10725c5 = c10725c6;
                                        c5457x = c5457x2;
                                        c5455v2 = c5455v3;
                                        list2 = list4;
                                        c5456w2 = c5456w;
                                        linkedHashMap = linkedHashMap2;
                                        i11 = i15;
                                        sharedPreferences2 = sharedPreferences3;
                                        c5455v = c5455v4;
                                        list3 = list5;
                                        if (i11 > 0) {
                                        }
                                        throw th;
                                    }
                                    i15 = i11;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                c10725c5 = c10725c6;
                                c5457x = c5457x2;
                                c5455v2 = c5455v3;
                                list2 = list4;
                                c5456w2 = c5456w;
                                linkedHashMap = linkedHashMap2;
                                sharedPreferences2 = sharedPreferences3;
                                c5455v = c5455v4;
                                list3 = list5;
                                if (i11 > 0) {
                                }
                                throw th;
                            }
                        }
                        i15 = i11;
                        if (i15 != 0 && c5319y02.f21522a == 0) {
                            throw new IllegalStateException("Chapter announcements are temporarily unavailable. Try again shortly.");
                        }
                        list10 = list5;
                        m8786c = m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2);
                        m8776s(sharedPreferences3, m8786c);
                        if (i15 > 0) {
                            try {
                                m8776s(sharedPreferences3, m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2));
                            } catch (Throwable th14) {
                                th = th14;
                                c10725c = c10725c6;
                                c10725c.m17201f(null);
                                throw th;
                            }
                        }
                        c10725c8 = c10725c6;
                        c10725c8.m17201f(null);
                        return m8786c;
                    } catch (Throwable th15) {
                        th = th15;
                        list10 = list5;
                        c10725c5 = c10725c6;
                        c5457x = c5457x2;
                        c5455v2 = c5455v3;
                        list2 = list4;
                        c5456w2 = c5456w;
                        linkedHashMap = linkedHashMap2;
                    }
                }
                c5456w2 = c5456w;
                c5455v2 = c5455v9;
                list3 = list11;
                linkedHashMap = linkedHashMap6;
                list2 = list12;
                sharedPreferences2 = sharedPreferences4;
                if (i11 > 0) {
                    try {
                        m8776s(sharedPreferences2, m8777t(c5457x, c5455v, c5455v2, list2, list3, c5456w2, linkedHashMap));
                    } catch (Throwable th16) {
                        th = th16;
                        c10725c = c10725c5;
                        c10725c.m17201f(null);
                        throw th;
                    }
                }
                throw th;
            } else {
                currentTimeMillis = c5266g0.f21263F;
                z8 = c5266g0.f21262E;
                List list16 = (List) c5266g0.f21275v;
                sharedPreferences = (SharedPreferences) c5266g0.f21274u;
                c5319y0 = (C5319Y0) c5266g0.f21273t;
                interfaceC5044e = (InterfaceC5044e) c5266g0.f21272s;
                list = (List) c5266g0.f21271r;
                ?? r15 = c5266g0.f21270q;
                AbstractC4759u.m7881Y(obj);
                m13230k = obj;
                m2323i1 = list16;
                c6 = 1;
                c10725c4 = r15;
                List list17 = (List) m13230k;
                ArrayList arrayList7 = new ArrayList();
                it = list17.iterator();
                while (it.hasNext()) {
                    Object obj3 = ((C0914m) ((C0911j) it.next()).m1987b()).f3271m;
                    C1157z c1157z = C1157z.f3959m;
                    List list18 = m2323i1;
                    if (obj3 instanceof C0913l) {
                        obj3 = c1157z;
                    }
                    AbstractC1154w.m2361v0(arrayList7, (Iterable) obj3);
                    m2323i1 = list18;
                }
                List list19 = m2323i1;
                HashSet hashSet = new HashSet();
                arrayList = new ArrayList();
                size = arrayList7.size();
                i9 = 0;
                while (i9 < size) {
                    SharedPreferences sharedPreferences5 = sharedPreferences;
                    Object obj4 = arrayList7.get(i9);
                    int i21 = i9 + 1;
                    if (hashSet.add(((C5387p2) obj4).f21902b)) {
                        arrayList.add(obj4);
                    }
                    sharedPreferences = sharedPreferences5;
                    i9 = i21;
                }
                SharedPreferences sharedPreferences6 = sharedPreferences;
                arrayList2 = new ArrayList();
                for (Object obj5 : list17) {
                    if (((C0914m) ((C0911j) obj5).m1987b()).f3271m instanceof C0913l) {
                        arrayList2.add(obj5);
                    }
                }
                arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                size2 = arrayList2.size();
                i10 = 0;
                while (true) {
                    str = "Shonen Jump";
                    interfaceC5044e2 = interfaceC5044e;
                    if (i10 < size2) {
                        break;
                    }
                    Object obj6 = arrayList2.get(i10);
                    i10++;
                    ArrayList arrayList8 = arrayList2;
                    CharSequence charSequence = (CharSequence) ((C0911j) obj6).m1986a();
                    int i22 = size2;
                    m12340O0 = AbstractC7049p.m12340O0(charSequence, "/vizmanga/", false);
                    if (m12340O0) {
                        str = "VIZ Manga";
                    }
                    arrayList3.add(str);
                    interfaceC5044e = interfaceC5044e2;
                    size2 = i22;
                    arrayList2 = arrayList8;
                }
                Set m2337w1 = AbstractC1147p.m2337w1(arrayList3);
                ArrayList arrayList9 = new ArrayList();
                it2 = list17.iterator();
                while (it2.hasNext()) {
                    Throwable m1988a = C0914m.m1988a(((C0914m) ((C0911j) it2.next()).m1987b()).f3271m);
                    Set set = m2337w1;
                    C5383o2 c5383o2 = m1988a instanceof C5383o2 ? (C5383o2) m1988a : null;
                    if (c5383o2 != null) {
                        arrayList9.add(c5383o2);
                    }
                    m2337w1 = set;
                }
                Set set2 = m2337w1;
                it3 = arrayList9.iterator();
                if (it3.hasNext()) {
                    l8 = null;
                } else {
                    l8 = new Long(((C5383o2) it3.next()).f21895m);
                    while (it3.hasNext()) {
                        Iterator it11 = it3;
                        Long l9 = new Long(((C5383o2) it3.next()).f21895m);
                        if (l8.compareTo(l9) < 0) {
                            l8 = l9;
                        }
                        it3 = it11;
                    }
                }
                if (l8 != null) {
                    sharedPreferences6.edit().putLong("retryAt", l8.longValue()).apply();
                }
                if (!arrayList.isEmpty()) {
                    throw new IllegalStateException("Publisher schedules could not be reached. Try refreshing later.");
                }
                ArrayList arrayList10 = new ArrayList();
                for (C5379n2 c5379n2 : list) {
                    AbstractC1154w.m2361v0(arrayList10, AbstractC1148q.m2345h0(AbstractC5275J0.m8807g(c5379n2.f21845b), AbstractC5275J0.m8807g(c5379n2.f21846c)));
                }
                Set m2337w12 = AbstractC1147p.m2337w1(arrayList10);
                ArrayList arrayList11 = new ArrayList();
                int size4 = arrayList.size();
                int i23 = 0;
                while (i23 < size4) {
                    int i24 = size4;
                    Object obj7 = arrayList.get(i23);
                    i23++;
                    Long l10 = l8;
                    if (m2337w12.contains(AbstractC5275J0.m8807g(((C5387p2) obj7).f21901a))) {
                        arrayList11.add(obj7);
                    }
                    size4 = i24;
                    l8 = l10;
                }
                Long l11 = l8;
                ArrayList arrayList12 = new ArrayList();
                int size5 = arrayList.size();
                int i25 = 0;
                while (i25 < size5) {
                    Object obj8 = arrayList.get(i25);
                    i25++;
                    int i26 = size5;
                    if (AbstractC5444k.m9023c(((C5387p2) obj8).m8872a(), "Shonen Jump")) {
                        arrayList12.add(obj8);
                    }
                    size5 = i26;
                }
                ArrayList arrayList13 = new ArrayList();
                int size6 = arrayList.size();
                int i27 = 0;
                while (i27 < size6) {
                    Object obj9 = arrayList.get(i27);
                    i27++;
                    int i28 = size6;
                    if (AbstractC5444k.m9023c(((C5387p2) obj9).m8872a(), "VIZ Manga")) {
                        arrayList13.add(obj9);
                    }
                    size6 = i28;
                }
                C6434f m6345m0 = AbstractC3487a.m6345m0(0, Math.max(arrayList12.size(), arrayList13.size()));
                ArrayList arrayList14 = new ArrayList();
                Iterator it12 = m6345m0.iterator();
                while (((C6433e) it12).hasNext()) {
                    int mo2221a = ((AbstractC1124F) it12).mo2221a();
                    Iterator it13 = it12;
                    ?? r72 = new C5387p2[2];
                    r72[0] = AbstractC1147p.m2302N0(mo2221a, arrayList12);
                    r72[c6] = AbstractC1147p.m2302N0(mo2221a, arrayList13);
                    AbstractC1154w.m2361v0(arrayList14, AbstractC1148q.m2346i0(r72));
                    it12 = it13;
                }
                ArrayList arrayList15 = new ArrayList();
                int size7 = arrayList.size();
                int i29 = 0;
                while (i29 < size7) {
                    Object obj10 = arrayList.get(i29);
                    int i30 = i29 + 1;
                    ArrayList arrayList16 = arrayList;
                    int i31 = size7;
                    if (AbstractC1130L.m2244W("onepiece", "spyxfamily", "dandadan").contains(AbstractC5275J0.m8807g(((C5387p2) obj10).f21901a))) {
                        arrayList15.add(obj10);
                    }
                    arrayList = arrayList16;
                    size7 = i31;
                    i29 = i30;
                }
                ArrayList m2317c1 = AbstractC1147p.m2317c1(AbstractC1147p.m2317c1(arrayList11, arrayList15), AbstractC1147p.m2326l1(arrayList14, 8));
                HashSet hashSet2 = new HashSet();
                ArrayList arrayList17 = new ArrayList();
                int size8 = m2317c1.size();
                int i32 = 0;
                while (i32 < size8) {
                    Object obj11 = m2317c1.get(i32);
                    i32++;
                    if (hashSet2.add(((C5387p2) obj11).f21902b)) {
                        arrayList17.add(obj11);
                    }
                }
                List m2326l1 = AbstractC1147p.m2326l1(arrayList17, 32);
                LinkedHashMap m2235n0 = AbstractC1125G.m2235n0(c5319y0.m8815c());
                List m8804d = AbstractC5275J0.m8804d(m2326l1, m2235n0, currentTimeMillis, z8);
                minusDays = LocalDate.now(AbstractC5275J0.m8802b()).minusDays(45L);
                C5457x c5457x5 = new C5457x();
                List list20 = c5319y0.f21523b;
                ArrayList arrayList18 = new ArrayList();
                for (Object obj12 : list20) {
                    if (((C5318Y) obj12).m8810b().compareTo((ChronoLocalDate) minusDays) >= 0) {
                        arrayList18.add(obj12);
                    }
                }
                c5457x5.f22113m = arrayList18;
                c5455v = new C5455v();
                C5455v c5455v10 = new C5455v();
                c5455v10.f22111m = set2.size();
                c5456w = new C5456w();
                c5456w.f22112m = l11 != null ? l11.longValue() : 0L;
                try {
                    Iterator it14 = m8804d.iterator();
                    list4 = list19;
                    list5 = m8804d;
                    c5455v3 = c5455v10;
                    c5319y02 = c5319y0;
                    c10725c6 = c10725c4;
                    interfaceC5044e3 = interfaceC5044e2;
                    linkedHashMap2 = m2235n0;
                    c5457x2 = c5457x5;
                    it4 = it14;
                    i11 = 0;
                    c5455v4 = c5455v;
                    sharedPreferences3 = sharedPreferences6;
                    if (it4.hasNext()) {
                    }
                    i15 = i11;
                    if (i15 != 0) {
                    }
                    list10 = list5;
                    m8786c = m8777t(c5457x2, c5455v4, c5455v3, list4, list10, c5456w, linkedHashMap2);
                    m8776s(sharedPreferences3, m8786c);
                    if (i15 > 0) {
                    }
                    c10725c8 = c10725c6;
                    c10725c8.m17201f(null);
                    return m8786c;
                } catch (Throwable th17) {
                    th = th17;
                    list2 = list19;
                    list3 = m8804d;
                    linkedHashMap = m2235n0;
                    c5455v2 = c5455v10;
                    c5456w2 = c5456w;
                    c10725c5 = c10725c4;
                    sharedPreferences2 = sharedPreferences6;
                    c5457x = c5457x5;
                    i11 = 0;
                }
            }
            C10725c c10725c12 = C5269H0.f21286a;
            m8786c = C5269H0.m8786c(context);
            currentTimeMillis = System.currentTimeMillis();
            List list21 = list;
            c6 = 1;
            ArrayList arrayList19 = new ArrayList(AbstractC1149r.m2354q0(list21, 10));
            Iterator it15 = list21.iterator();
            while (it15.hasNext()) {
                arrayList19.add(AbstractC5275J0.m8807g(((C5379n2) it15.next()).f21845b));
            }
            m2323i1 = AbstractC1147p.m2323i1(AbstractC1147p.m2295G0(arrayList19));
            sharedPreferences = context.getSharedPreferences("frog_manga_schedule", 0);
            long j8 = sharedPreferences.getLong("retryAt", 0L);
            long j9 = m8786c.f21522a;
            if (currentTimeMillis >= j8) {
                long j10 = m8786c.f21525d + m8786c.f21527f > 0 ? 300000L : 3600000L;
                if (!z8 && j9 > 0) {
                    long j11 = currentTimeMillis - j9;
                    if (0 <= j11 && j11 < j10 && AbstractC5444k.m9023c(m8786c.m8814b(), m2323i1)) {
                        c10725c8 = c10725c3;
                    }
                }
                C5263F0 c5263f0 = new C5263F0();
                c5266g0.f21270q = c10725c3;
                c5266g0.f21271r = list;
                c5266g0.f21272s = interfaceC5044e;
                c5266g0.f21273t = m8786c;
                c5266g0.f21274u = sharedPreferences;
                c5266g0.f21275v = m2323i1;
                c5266g0.f21262E = z8;
                c5266g0.f21263F = currentTimeMillis;
                c5266g0.f21265H = 2;
                m13230k = AbstractC7635F.m13230k(c5263f0, c5266g0);
                if (m13230k == enumC2975a5) {
                    return enumC2975a5;
                }
                c5319y0 = m8786c;
                c10725c4 = c10725c3;
                List list172 = (List) m13230k;
                ArrayList arrayList72 = new ArrayList();
                it = list172.iterator();
                while (it.hasNext()) {
                }
                List list192 = m2323i1;
                HashSet hashSet3 = new HashSet();
                arrayList = new ArrayList();
                size = arrayList72.size();
                i9 = 0;
                while (i9 < size) {
                }
                SharedPreferences sharedPreferences62 = sharedPreferences;
                arrayList2 = new ArrayList();
                while (r5.hasNext()) {
                }
                arrayList3 = new ArrayList(AbstractC1149r.m2354q0(arrayList2, 10));
                size2 = arrayList2.size();
                i10 = 0;
                while (true) {
                    str = "Shonen Jump";
                    interfaceC5044e2 = interfaceC5044e;
                    if (i10 < size2) {
                    }
                    arrayList3.add(str);
                    interfaceC5044e = interfaceC5044e2;
                    size2 = i22;
                    arrayList2 = arrayList8;
                }
                Set m2337w13 = AbstractC1147p.m2337w1(arrayList3);
                ArrayList arrayList92 = new ArrayList();
                it2 = list172.iterator();
                while (it2.hasNext()) {
                }
                Set set22 = m2337w13;
                it3 = arrayList92.iterator();
                if (it3.hasNext()) {
                }
                if (l8 != null) {
                }
                if (!arrayList.isEmpty()) {
                }
            } else {
                if (j9 <= 0) {
                    throw new IllegalStateException(("Publisher is cooling down. Try again after " + DateFormat.getTimeInstance(i8).format(new Date(j8)) + ".").toString());
                }
                m8786c = C5319Y0.m8813a(m8786c, null, j8, 191);
                c10725c8 = c10725c3;
            }
            c10725c8.m17201f(null);
            return m8786c;
        } catch (Throwable th18) {
            th = th18;
        }
    }
}
