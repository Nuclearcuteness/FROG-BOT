package p193W4;

import android.content.Context;
import android.graphics.BitmapFactory;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1145n;
import p050F6.AbstractC1147p;
import p050F6.AbstractC1148q;
import p059G6.C1330h;
import p068H7.C1497g;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3488b;
import p150R4.C3906j3;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p186V6.InterfaceC5045f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p320k5.AbstractC9136P6;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p442z0.AbstractC12295c;
import p449z7.AbstractC12477K;
import p449z7.C12470D;
import p449z7.C12472F;
import p449z7.C12476J;

/* renamed from: W4.G */
/* loaded from: classes3.dex */
public final class C5265G extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public Iterator f21239A;

    /* renamed from: B */
    public int f21240B;

    /* renamed from: C */
    public int f21241C;

    /* renamed from: D */
    public final /* synthetic */ List f21242D;

    /* renamed from: E */
    public final /* synthetic */ Context f21243E;

    /* renamed from: F */
    public final /* synthetic */ C5379n2 f21244F;

    /* renamed from: G */
    public final /* synthetic */ C5359i2 f21245G;

    /* renamed from: H */
    public final /* synthetic */ C5411w f21246H;

    /* renamed from: I */
    public final /* synthetic */ AbstractC3103i f21247I;

    /* renamed from: q */
    public File f21248q;

    /* renamed from: r */
    public InterfaceC10723a f21249r;

    /* renamed from: s */
    public Context f21250s;

    /* renamed from: t */
    public C5379n2 f21251t;

    /* renamed from: u */
    public C5359i2 f21252u;

    /* renamed from: v */
    public C5411w f21253v;

    /* renamed from: w */
    public List f21254w;

    /* renamed from: x */
    public InterfaceC5045f f21255x;

    /* renamed from: y */
    public File f21256y;

    /* renamed from: z */
    public JSONArray f21257z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C5265G(List list, Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w, InterfaceC5045f interfaceC5045f, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21242D = list;
        this.f21243E = context;
        this.f21244F = c5379n2;
        this.f21245G = c5359i2;
        this.f21246H = c5411w;
        this.f21247I = (AbstractC3103i) interfaceC5045f;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5265G) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [M6.i, V6.f] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        ?? r62 = this.f21247I;
        return new C5265G(this.f21242D, this.f21243E, this.f21244F, this.f21245G, this.f21246H, r62, interfaceC2717d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x039c, code lost:
    
        p129P.AbstractC3488b.m6408s(r8, null);
        r8 = new android.graphics.BitmapFactory.Options();
        r8.inJustDecodeBounds = true;
        android.graphics.BitmapFactory.decodeFile(r6.getPath(), r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x03b0, code lost:
    
        if (r8.outWidth <= 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x03b4, code lost:
    
        if (r8.outHeight <= 0) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x03ba, code lost:
    
        if (r6.renameTo(r3) == false) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x03bc, code lost:
    
        r9.put(r0);
        r0 = p442z0.AbstractC12295c.m19530g(r4);
        r3 = p442z0.AbstractC12295c.m19530g(r19.size());
        r32.f21248q = r7;
        r32.f21249r = r2;
        r32.f21250s = r5;
        r32.f21251t = r29;
        r32.f21252u = r33;
        r32.f21253v = r28;
        r32.f21254w = r19;
        r32.f21255x = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x03e9, code lost:
    
        r13 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x03eb, code lost:
    
        r32.f21256y = r13;
        r32.f21257z = r9;
        r32.f21239A = r23;
        r32.f21240B = r4;
        r32.f21241C = 3;
        r0 = r22.mo360e(r0, r3, r32);
        r3 = r21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0400, code lost:
    
        if (r0 != r3) goto L121;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0403, code lost:
    
        r13 = r28;
        r10 = r13;
        r15 = r29;
        r8 = r23;
        r11 = r22;
        r14 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:?, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0413, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0414, code lost:
    
        r10 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0424, code lost:
    
        throw new java.lang.IllegalStateException("Could not keep the downloaded page");
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x042e, code lost:
    
        throw new java.lang.IllegalStateException("The source returned an unreadable page.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0417, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0418, code lost:
    
        r13 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x042f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0435, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x045b, code lost:
    
        throw new java.lang.IllegalStateException(("Page " + r4 + " was empty").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x045c, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x038c, code lost:
    
        throw new java.lang.IllegalStateException(("Page " + r4 + " is too large").toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x038d, code lost:
    
        r33 = r14;
        r29 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0393, code lost:
    
        if (r26 <= 0) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0396, code lost:
    
        p129P.AbstractC3488b.m6408s(r11, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0399, code lost:
    
        p129P.AbstractC3488b.m6408s(r12, null);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0582 A[Catch: all -> 0x0034, TryCatch #14 {all -> 0x0034, blocks: (B:9:0x002b, B:13:0x01ac, B:15:0x01b2, B:17:0x01ba, B:20:0x01cf, B:21:0x01d3, B:26:0x0204, B:28:0x0239, B:30:0x0240, B:32:0x0244, B:34:0x0248, B:43:0x02ac, B:44:0x02dc, B:45:0x02ea, B:47:0x02f0, B:51:0x0314, B:52:0x0320, B:148:0x049c, B:149:0x049f, B:101:0x039c, B:103:0x03b2, B:105:0x03b6, B:107:0x03bc, B:110:0x03eb, B:116:0x057c, B:118:0x0582, B:119:0x0585, B:121:0x058e, B:123:0x05a2, B:125:0x05a5, B:128:0x05aa, B:130:0x05b1, B:132:0x05bf, B:133:0x041b, B:134:0x0424, B:135:0x0425, B:136:0x042e, B:176:0x04a8, B:177:0x04ae, B:178:0x04af, B:179:0x04d0, B:218:0x0570, B:223:0x0578, B:224:0x0579, B:244:0x00e0, B:247:0x00f2, B:249:0x015e, B:251:0x0164, B:253:0x016e, B:256:0x0175, B:257:0x017c, B:258:0x017d, B:260:0x0183, B:263:0x018a, B:264:0x0191, B:265:0x0192, B:267:0x0195), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x058e A[Catch: all -> 0x0034, TryCatch #14 {all -> 0x0034, blocks: (B:9:0x002b, B:13:0x01ac, B:15:0x01b2, B:17:0x01ba, B:20:0x01cf, B:21:0x01d3, B:26:0x0204, B:28:0x0239, B:30:0x0240, B:32:0x0244, B:34:0x0248, B:43:0x02ac, B:44:0x02dc, B:45:0x02ea, B:47:0x02f0, B:51:0x0314, B:52:0x0320, B:148:0x049c, B:149:0x049f, B:101:0x039c, B:103:0x03b2, B:105:0x03b6, B:107:0x03bc, B:110:0x03eb, B:116:0x057c, B:118:0x0582, B:119:0x0585, B:121:0x058e, B:123:0x05a2, B:125:0x05a5, B:128:0x05aa, B:130:0x05b1, B:132:0x05bf, B:133:0x041b, B:134:0x0424, B:135:0x0425, B:136:0x042e, B:176:0x04a8, B:177:0x04ae, B:178:0x04af, B:179:0x04d0, B:218:0x0570, B:223:0x0578, B:224:0x0579, B:244:0x00e0, B:247:0x00f2, B:249:0x015e, B:251:0x0164, B:253:0x016e, B:256:0x0175, B:257:0x017c, B:258:0x017d, B:260:0x0183, B:263:0x018a, B:264:0x0191, B:265:0x0192, B:267:0x0195), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x05b1 A[Catch: all -> 0x0034, LOOP:3: B:129:0x05af->B:130:0x05b1, LOOP_END, TryCatch #14 {all -> 0x0034, blocks: (B:9:0x002b, B:13:0x01ac, B:15:0x01b2, B:17:0x01ba, B:20:0x01cf, B:21:0x01d3, B:26:0x0204, B:28:0x0239, B:30:0x0240, B:32:0x0244, B:34:0x0248, B:43:0x02ac, B:44:0x02dc, B:45:0x02ea, B:47:0x02f0, B:51:0x0314, B:52:0x0320, B:148:0x049c, B:149:0x049f, B:101:0x039c, B:103:0x03b2, B:105:0x03b6, B:107:0x03bc, B:110:0x03eb, B:116:0x057c, B:118:0x0582, B:119:0x0585, B:121:0x058e, B:123:0x05a2, B:125:0x05a5, B:128:0x05aa, B:130:0x05b1, B:132:0x05bf, B:133:0x041b, B:134:0x0424, B:135:0x0425, B:136:0x042e, B:176:0x04a8, B:177:0x04ae, B:178:0x04af, B:179:0x04d0, B:218:0x0570, B:223:0x0578, B:224:0x0579, B:244:0x00e0, B:247:0x00f2, B:249:0x015e, B:251:0x0164, B:253:0x016e, B:256:0x0175, B:257:0x017c, B:258:0x017d, B:260:0x0183, B:263:0x018a, B:264:0x0191, B:265:0x0192, B:267:0x0195), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x01b2 A[Catch: all -> 0x0034, Exception -> 0x04a4, TryCatch #14 {all -> 0x0034, blocks: (B:9:0x002b, B:13:0x01ac, B:15:0x01b2, B:17:0x01ba, B:20:0x01cf, B:21:0x01d3, B:26:0x0204, B:28:0x0239, B:30:0x0240, B:32:0x0244, B:34:0x0248, B:43:0x02ac, B:44:0x02dc, B:45:0x02ea, B:47:0x02f0, B:51:0x0314, B:52:0x0320, B:148:0x049c, B:149:0x049f, B:101:0x039c, B:103:0x03b2, B:105:0x03b6, B:107:0x03bc, B:110:0x03eb, B:116:0x057c, B:118:0x0582, B:119:0x0585, B:121:0x058e, B:123:0x05a2, B:125:0x05a5, B:128:0x05aa, B:130:0x05b1, B:132:0x05bf, B:133:0x041b, B:134:0x0424, B:135:0x0425, B:136:0x042e, B:176:0x04a8, B:177:0x04ae, B:178:0x04af, B:179:0x04d0, B:218:0x0570, B:223:0x0578, B:224:0x0579, B:244:0x00e0, B:247:0x00f2, B:249:0x015e, B:251:0x0164, B:253:0x016e, B:256:0x0175, B:257:0x017c, B:258:0x017d, B:260:0x0183, B:263:0x018a, B:264:0x0191, B:265:0x0192, B:267:0x0195), top: B:2:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x04af A[Catch: all -> 0x0034, Exception -> 0x0413, TryCatch #9 {Exception -> 0x0413, blocks: (B:148:0x049c, B:149:0x049f, B:110:0x03eb, B:133:0x041b, B:134:0x0424, B:135:0x0425, B:136:0x042e, B:176:0x04a8, B:177:0x04ae, B:178:0x04af, B:179:0x04d0, B:218:0x0570, B:223:0x0578, B:224:0x0579), top: B:109:0x03eb }] */
    /* JADX WARN: Type inference failed for: r10v1, types: [M6.i] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0403 -> B:11:0x040a). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        File m8781d;
        Context context;
        C5379n2 c5379n2;
        C5359i2 c5359i2;
        C5411w c5411w;
        List list;
        InterfaceC5045f interfaceC5045f;
        InterfaceC10723a interfaceC10723a;
        List m8782e;
        File file;
        C5359i2 c5359i22;
        C5379n2 c5379n22;
        File file2;
        Iterator it;
        C5411w c5411w2;
        Context context2;
        InterfaceC5045f interfaceC5045f2;
        JSONArray jSONArray;
        List list2;
        int i8;
        InterfaceC10723a interfaceC10723a2;
        File[] listFiles;
        int i9;
        int size;
        InterfaceC10723a interfaceC10723a3;
        String m12376y1;
        List list3;
        int i10;
        C1497g m19712b;
        C12470D c12470d;
        C12476J m2010f;
        AbstractC12477K abstractC12477K;
        FileOutputStream fileOutputStream;
        InputStream m19742b;
        Throwable th;
        byte[] bArr;
        long j8;
        EnumC2975a enumC2975a;
        EnumC2975a enumC2975a2 = EnumC2975a.f10724m;
        int i11 = this.f21241C;
        try {
            if (i11 == 0) {
                AbstractC4759u.m7881Y(obj);
                if (this.f21242D.isEmpty()) {
                    throw new IllegalArgumentException("This chapter contains no pages");
                }
                C12470D c12470d2 = C5268H.f21283a;
                m8781d = C5268H.m8781d(this.f21243E, this.f21244F, this.f21245G, this.f21246H);
                File canonicalFile = m8781d.getCanonicalFile();
                AbstractC5444k.m9027g(canonicalFile, "getCanonicalFile(...)");
                InterfaceC10723a m8780c = C5268H.m8780c(canonicalFile);
                context = this.f21243E;
                c5379n2 = this.f21244F;
                c5359i2 = this.f21245G;
                c5411w = this.f21246H;
                list = this.f21242D;
                ?? r10 = this.f21247I;
                this.f21248q = m8781d;
                this.f21249r = m8780c;
                this.f21250s = context;
                this.f21251t = c5379n2;
                this.f21252u = c5359i2;
                this.f21253v = c5411w;
                this.f21254w = list;
                this.f21255x = (InterfaceC5045f) r10;
                this.f21241C = 1;
                C10725c c10725c = (C10725c) m8780c;
                Object m17199d = c10725c.m17199d(this);
                interfaceC10723a = c10725c;
                interfaceC5045f = r10;
                if (m17199d == enumC2975a2) {
                    return enumC2975a2;
                }
            } else if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = this.f21240B;
                    Iterator it2 = this.f21239A;
                    JSONArray jSONArray2 = this.f21257z;
                    file = this.f21256y;
                    InterfaceC5045f interfaceC5045f3 = this.f21255x;
                    List list4 = this.f21254w;
                    C5411w c5411w3 = this.f21253v;
                    C5359i2 c5359i23 = this.f21252u;
                    C5379n2 c5379n23 = this.f21251t;
                    Context context3 = this.f21250s;
                    InterfaceC10723a interfaceC10723a4 = this.f21249r;
                    File file3 = this.f21248q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        c5379n22 = c5379n23;
                        jSONArray = jSONArray2;
                        context2 = context3;
                        c5411w2 = c5411w3;
                        list3 = list4;
                        enumC2975a = enumC2975a2;
                        it = it2;
                        i10 = i12;
                        interfaceC10723a3 = interfaceC10723a4;
                        c5359i22 = c5359i23;
                        interfaceC5045f2 = interfaceC5045f3;
                        file2 = file3;
                    } catch (Exception e3) {
                        e = e3;
                        listFiles = file.listFiles();
                        if (listFiles == null) {
                        }
                        ArrayList arrayList = new ArrayList();
                        while (r14 < r5) {
                        }
                        i9 = 0;
                        size = arrayList.size();
                        while (i9 < size) {
                        }
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        ((C10725c) interfaceC10723a4).m17201f(null);
                        throw th;
                    }
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f21240B;
                    it = this.f21239A;
                    jSONArray = this.f21257z;
                    file = this.f21256y;
                    interfaceC5045f2 = this.f21255x;
                    List list5 = this.f21254w;
                    c5411w2 = this.f21253v;
                    c5359i22 = this.f21252u;
                    c5379n22 = this.f21251t;
                    context2 = this.f21250s;
                    interfaceC10723a3 = this.f21249r;
                    file2 = this.f21248q;
                    try {
                        AbstractC4759u.m7881Y(obj);
                        enumC2975a = enumC2975a2;
                        list3 = list5;
                    } catch (Exception e8) {
                        e = e8;
                        listFiles = file.listFiles();
                        if (listFiles == null) {
                            listFiles = new File[0];
                        }
                        ArrayList arrayList2 = new ArrayList();
                        for (File file4 : listFiles) {
                            String name = file4.getName();
                            AbstractC5444k.m9027g(name, "getName(...)");
                            if (AbstractC7056w.m12383A0(name, ".part", false)) {
                                arrayList2.add(file4);
                            }
                        }
                        i9 = 0;
                        size = arrayList2.size();
                        while (i9 < size) {
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            ((File) obj2).delete();
                        }
                        throw e;
                    }
                }
                enumC2975a2 = enumC2975a;
                i8 = i10;
                list2 = list3;
                interfaceC10723a3 = interfaceC10723a3;
                try {
                    if (it.hasNext()) {
                        Object next = it.next();
                        int i13 = i8 + 1;
                        if (i8 < 0) {
                            AbstractC1148q.m2353p0();
                            throw null;
                        }
                        try {
                            String str = (String) next;
                            AbstractC7635F.m13232m(mo620h());
                            int i14 = i8;
                            m12376y1 = AbstractC7049p.m12376y1('?', str, str);
                            String lowerCase = AbstractC7049p.m12375x1('.', m12376y1, m12376y1).toLowerCase(Locale.ROOT);
                            AbstractC5444k.m9027g(lowerCase, "toLowerCase(...)");
                            EnumC2975a enumC2975a3 = enumC2975a2;
                            InterfaceC5045f interfaceC5045f4 = interfaceC5045f2;
                            if (!AbstractC1130L.m2244W("jpg", "jpeg", "png", "webp", "avif").contains(lowerCase)) {
                                lowerCase = null;
                            }
                            if (lowerCase == null) {
                                lowerCase = "jpg";
                            }
                            String str2 = "page_" + AbstractC7049p.m12361j1(3, String.valueOf(i14)) + "." + lowerCase;
                            File file5 = new File(file, str2);
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            if (file5.isFile()) {
                                BitmapFactory.decodeFile(file5.getPath(), options);
                            }
                            if (options.outWidth <= 0 || options.outHeight <= 0) {
                                try {
                                    try {
                                        i10 = i13;
                                        file5.delete();
                                        File file6 = new File(file, str2 + ".part");
                                        file6.delete();
                                        C12472F c12472f = new C12472F();
                                        c12472f.m19719i(str);
                                        C5257D0 c5257d0 = C5257D0.f21180a;
                                        Iterator it3 = ((C1330h) C5257D0.m8766n(c5359i22, c5411w2.m8876a()).entrySet()).iterator();
                                        while (it3.hasNext()) {
                                            Map.Entry entry = (Map.Entry) it3.next();
                                            Iterator it4 = it3;
                                            Iterator it5 = it;
                                            c12472f.m19715e((String) entry.getKey(), (String) entry.getValue());
                                            it3 = it4;
                                            it = it5;
                                        }
                                        Iterator it6 = it;
                                        m19712b = c12472f.m19712b();
                                        c12470d = C5268H.f21283a;
                                        if (abstractC12477K == null) {
                                            throw new IllegalStateException(("Page " + i10 + " was empty").toString());
                                        }
                                        try {
                                            fileOutputStream = new FileOutputStream(file6);
                                            try {
                                                m19742b = abstractC12477K.m19742b();
                                                bArr = new byte[32768];
                                                j8 = 0;
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                        }
                                        File file7 = file;
                                        try {
                                            while (true) {
                                                AbstractC7635F.m13232m(mo620h());
                                                C5411w c5411w4 = c5411w2;
                                                int read = m19742b.read(bArr);
                                                if (read < 0) {
                                                    break;
                                                }
                                                C5359i2 c5359i24 = c5359i22;
                                                C5379n2 c5379n24 = c5379n22;
                                                j8 += read;
                                                if (j8 > 25000000) {
                                                    break;
                                                }
                                                try {
                                                    fileOutputStream.write(bArr, 0, read);
                                                    c5359i22 = c5359i24;
                                                    c5411w2 = c5411w4;
                                                    c5379n22 = c5379n24;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                }
                                                th = th5;
                                                throw th;
                                            }
                                            throw th;
                                        } catch (Throwable th6) {
                                            try {
                                                AbstractC3488b.m6408s(m19742b, th);
                                                throw th6;
                                            } catch (Throwable th7) {
                                                th = th7;
                                                Throwable th8 = th;
                                                try {
                                                    throw th8;
                                                } catch (Throwable th9) {
                                                    AbstractC3488b.m6408s(fileOutputStream, th8);
                                                    throw th9;
                                                }
                                            }
                                        }
                                        th = th;
                                    } catch (Throwable th10) {
                                        th = th10;
                                        Throwable th11 = th;
                                        try {
                                            throw th11;
                                        } catch (Throwable th12) {
                                            AbstractC3488b.m6408s(m2010f, th11);
                                            throw th12;
                                        }
                                    }
                                    AbstractC9136P6.m15274d(m2010f);
                                    abstractC12477K = m2010f.f52606s;
                                } catch (Throwable th13) {
                                    th = th13;
                                }
                                m2010f = c12470d.m19710b(m19712b).m2010f();
                            } else {
                                jSONArray.put(str2);
                                Integer m19530g = AbstractC12295c.m19530g(i13);
                                Integer m19530g2 = AbstractC12295c.m19530g(list3.size());
                                this.f21248q = file2;
                                this.f21249r = interfaceC10723a3;
                                this.f21250s = context2;
                                this.f21251t = c5379n22;
                                this.f21252u = c5359i22;
                                this.f21253v = c5411w2;
                                this.f21254w = list3;
                                this.f21255x = interfaceC5045f4;
                                this.f21256y = file;
                                this.f21257z = jSONArray;
                                this.f21239A = it;
                                this.f21240B = i13;
                                this.f21241C = 2;
                                if (interfaceC5045f4.mo360e(m19530g, m19530g2, this) == enumC2975a3) {
                                    return enumC2975a3;
                                }
                                jSONArray = jSONArray;
                                context2 = context2;
                                c5411w2 = c5411w2;
                                list3 = list3;
                                enumC2975a = enumC2975a3;
                                it = it;
                                i10 = i13;
                                interfaceC10723a3 = interfaceC10723a3;
                                c5359i22 = c5359i22;
                                interfaceC5045f2 = interfaceC5045f4;
                                file2 = file2;
                            }
                            enumC2975a2 = enumC2975a;
                            i8 = i10;
                            list2 = list3;
                            interfaceC10723a3 = interfaceC10723a3;
                            if (it.hasNext()) {
                                C5411w c5411w5 = c5411w2;
                                File file8 = file;
                                List list6 = list2;
                                C5359i2 c5359i25 = c5359i22;
                                C5379n2 c5379n25 = c5379n22;
                                C12470D c12470d3 = C5268H.f21283a;
                                C5268H.m8779b(file8, c5379n25);
                                File file9 = new File(file8, "manifest.json");
                                String jSONArray3 = jSONArray.toString();
                                AbstractC5444k.m9027g(jSONArray3, "toString(...)");
                                AbstractC4000l.m7140B0(file9, jSONArray3, AbstractC7034a.f28352a);
                                synchronized (C5268H.f21284b) {
                                    try {
                                        File file10 = new File(file8.getParentFile(), file8.getName() + ".previous");
                                        if (file10.exists() && !file2.exists() && !file10.renameTo(file2)) {
                                            throw new IllegalStateException("Check failed.");
                                        }
                                        if (C5268H.m8782e(context2, c5379n25, c5359i25, c5411w5).size() != list6.size()) {
                                            if (file10.exists() && !AbstractC4000l.m7145v0(file10)) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            if (file2.exists() && !file2.renameTo(file10)) {
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            if (!file8.renameTo(file2)) {
                                                if (!file10.exists() || file10.renameTo(file2)) {
                                                    throw new IllegalStateException("Could not finish saving the chapter");
                                                }
                                                throw new IllegalStateException("Check failed.");
                                            }
                                            AbstractC4000l.m7145v0(file10);
                                        }
                                        AbstractC4000l.m7145v0(file8);
                                        m8782e = C5268H.m8782e(context2, c5379n25, c5359i25, c5411w5);
                                        interfaceC10723a2 = interfaceC10723a3;
                                    } finally {
                                    }
                                }
                                ((C10725c) interfaceC10723a2).m17201f(null);
                                return m8782e;
                            }
                        } catch (Exception e9) {
                            e = e9;
                            File file11 = file;
                        }
                        list3 = list2;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
            } else {
                InterfaceC5045f interfaceC5045f5 = this.f21255x;
                list = this.f21254w;
                c5411w = this.f21253v;
                c5359i2 = this.f21252u;
                c5379n2 = this.f21251t;
                context = this.f21250s;
                InterfaceC10723a interfaceC10723a5 = this.f21249r;
                m8781d = this.f21248q;
                AbstractC4759u.m7881Y(obj);
                interfaceC5045f = interfaceC5045f5;
                interfaceC10723a = interfaceC10723a5;
            }
            C12470D c12470d4 = C5268H.f21283a;
            m8782e = C5268H.m8782e(context, c5379n2, c5359i2, c5411w);
            if (m8782e.size() == list.size()) {
                ((C10725c) interfaceC10723a2).m17201f(null);
                return m8782e;
            }
            File file12 = new File(m8781d.getParentFile(), m8781d.getName() + ".partial");
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] bytes = AbstractC1147p.m2306R0(list, "\n", null, null, 0, null, null, 62).getBytes(AbstractC7034a.f28352a);
            AbstractC5444k.m9027g(bytes, "getBytes(...)");
            byte[] digest = messageDigest.digest(bytes);
            AbstractC5444k.m9027g(digest, "digest(...)");
            String m2280n0 = AbstractC1145n.m2280n0(digest, "", new C3906j3(28), 30);
            File file13 = new File(file12, "sources.sha256");
            if (file12.exists() && ((!file13.isFile() || !AbstractC5444k.m9023c(AbstractC4000l.m7148y0(file13), m2280n0)) && !AbstractC4000l.m7145v0(file12))) {
                throw new IllegalStateException("Could not reset the unfinished chapter");
            }
            if (!file12.isDirectory() && !file12.mkdirs()) {
                throw new IllegalStateException("Could not create manga download folder");
            }
            AbstractC4000l.m7140B0(file13, m2280n0, AbstractC7034a.f28352a);
            try {
                JSONArray jSONArray4 = new JSONArray();
                c5359i22 = c5359i2;
                c5379n22 = c5379n2;
                file2 = m8781d;
                it = list.iterator();
                c5411w2 = c5411w;
                context2 = context;
                interfaceC5045f2 = interfaceC5045f;
                file = file12;
                jSONArray = jSONArray4;
                list2 = list;
                i8 = 0;
                interfaceC10723a3 = interfaceC10723a;
                if (it.hasNext()) {
                }
            } catch (Exception e11) {
                e = e11;
                file = file12;
                listFiles = file.listFiles();
                if (listFiles == null) {
                }
                ArrayList arrayList22 = new ArrayList();
                while (r14 < r5) {
                }
                i9 = 0;
                size = arrayList22.size();
                while (i9 < size) {
                }
                throw e;
            }
        } catch (Throwable th14) {
            th = th14;
        }
    }
}
