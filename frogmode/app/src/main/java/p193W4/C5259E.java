package p193W4;

import android.content.Context;
import java.io.File;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p375q7.C10725c;
import p375q7.InterfaceC10723a;
import p449z7.C12470D;

/* renamed from: W4.E */
/* loaded from: classes3.dex */
public final class C5259E extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public File f21207q;

    /* renamed from: r */
    public InterfaceC10723a f21208r;

    /* renamed from: s */
    public int f21209s;

    /* renamed from: t */
    public final /* synthetic */ Context f21210t;

    /* renamed from: u */
    public final /* synthetic */ C5379n2 f21211u;

    /* renamed from: v */
    public final /* synthetic */ C5359i2 f21212v;

    /* renamed from: w */
    public final /* synthetic */ C5411w f21213w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5259E(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21210t = context;
        this.f21211u = c5379n2;
        this.f21212v = c5359i2;
        this.f21213w = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5259E) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5259E(this.f21210t, this.f21211u, this.f21212v, this.f21213w, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        File canonicalFile;
        InterfaceC10723a interfaceC10723a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21209s;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            Context context = this.f21210t;
            File canonicalFile2 = new File(context.getFilesDir(), "manga").getCanonicalFile();
            C12470D c12470d = C5268H.f21283a;
            canonicalFile = C5268H.m8781d(context, this.f21211u, this.f21212v, this.f21213w).getCanonicalFile();
            String path = canonicalFile.getPath();
            AbstractC5444k.m9027g(path, "getPath(...)");
            if (!AbstractC7056w.m12391I0(path, canonicalFile2.getPath() + File.separator, false)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            InterfaceC10723a m8780c = C5268H.m8780c(canonicalFile);
            this.f21207q = canonicalFile;
            this.f21208r = m8780c;
            this.f21209s = 1;
            C10725c c10725c = (C10725c) m8780c;
            if (c10725c.m17199d(this) == enumC2975a) {
                return enumC2975a;
            }
            interfaceC10723a = c10725c;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC10723a = this.f21208r;
            canonicalFile = this.f21207q;
            AbstractC4759u.m7881Y(obj);
        }
        try {
            File file = new File(canonicalFile.getParentFile(), canonicalFile.getName() + ".partial");
            if (file.exists() && !AbstractC4000l.m7145v0(file)) {
                throw new IllegalStateException("Could not remove unfinished chapter");
            }
            ((C10725c) interfaceC10723a).m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
