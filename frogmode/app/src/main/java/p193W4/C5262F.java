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

/* renamed from: W4.F */
/* loaded from: classes3.dex */
public final class C5262F extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C5411w f21222A;

    /* renamed from: q */
    public File f21223q;

    /* renamed from: r */
    public InterfaceC10723a f21224r;

    /* renamed from: s */
    public Context f21225s;

    /* renamed from: t */
    public C5379n2 f21226t;

    /* renamed from: u */
    public C5359i2 f21227u;

    /* renamed from: v */
    public C5411w f21228v;

    /* renamed from: w */
    public int f21229w;

    /* renamed from: x */
    public final /* synthetic */ Context f21230x;

    /* renamed from: y */
    public final /* synthetic */ C5379n2 f21231y;

    /* renamed from: z */
    public final /* synthetic */ C5359i2 f21232z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5262F(Context context, C5379n2 c5379n2, C5359i2 c5359i2, C5411w c5411w, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f21230x = context;
        this.f21231y = c5379n2;
        this.f21232z = c5359i2;
        this.f21222A = c5411w;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C5262F) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C5262F(this.f21230x, this.f21231y, this.f21232z, this.f21222A, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Context context;
        C5379n2 c5379n2;
        C5359i2 c5359i2;
        C5411w c5411w;
        File file;
        InterfaceC10723a interfaceC10723a;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i8 = this.f21229w;
        if (i8 == 0) {
            AbstractC4759u.m7881Y(obj);
            context = this.f21230x;
            File canonicalFile = new File(context.getFilesDir(), "manga").getCanonicalFile();
            C12470D c12470d = C5268H.f21283a;
            C5379n2 c5379n22 = this.f21231y;
            C5359i2 c5359i22 = this.f21232z;
            C5411w c5411w2 = this.f21222A;
            File canonicalFile2 = C5268H.m8781d(context, c5379n22, c5359i22, c5411w2).getCanonicalFile();
            String path = canonicalFile2.getPath();
            AbstractC5444k.m9027g(path, "getPath(...)");
            if (!AbstractC7056w.m12391I0(path, canonicalFile.getPath() + File.separator, false)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            InterfaceC10723a m8780c = C5268H.m8780c(canonicalFile2);
            this.f21223q = canonicalFile2;
            this.f21224r = m8780c;
            this.f21225s = context;
            this.f21226t = c5379n22;
            this.f21227u = c5359i22;
            this.f21228v = c5411w2;
            this.f21229w = 1;
            C10725c c10725c = (C10725c) m8780c;
            if (c10725c.m17199d(this) == enumC2975a) {
                return enumC2975a;
            }
            c5379n2 = c5379n22;
            c5359i2 = c5359i22;
            c5411w = c5411w2;
            file = canonicalFile2;
            interfaceC10723a = c10725c;
        } else {
            if (i8 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c5411w = this.f21228v;
            c5359i2 = this.f21227u;
            c5379n2 = this.f21226t;
            context = this.f21225s;
            interfaceC10723a = this.f21224r;
            file = this.f21223q;
            AbstractC4759u.m7881Y(obj);
        }
        try {
            if (file.exists() && !AbstractC4000l.m7145v0(file)) {
                throw new IllegalStateException("Could not remove saved chapter");
            }
            File file2 = new File(file.getParentFile(), file.getName() + ".partial");
            if (file2.exists() && !AbstractC4000l.m7145v0(file2)) {
                throw new IllegalStateException("Could not remove unfinished chapter");
            }
            new C5274J(context).m8796j(c5379n2, c5359i2, c5411w);
            ((C10725c) interfaceC10723a).m17201f(null);
            return C0900B.f3255a;
        } catch (Throwable th) {
            ((C10725c) interfaceC10723a).m17201f(null);
            throw th;
        }
    }
}
