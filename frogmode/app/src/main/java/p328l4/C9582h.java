package p328l4;

import android.webkit.MimeTypeMap;
import java.io.File;
import p093K6.InterfaceC2717d;
import p100L4.C2792A;
import p136P7.AbstractC3594p;
import p136P7.C3565A;
import p152R6.AbstractC4000l;
import p299i4.C7790m;
import p299i4.EnumC7783f;

/* renamed from: l4.h */
/* loaded from: classes3.dex */
public final class C9582h implements InterfaceC9581g {

    /* renamed from: a */
    public final File f40387a;

    public C9582h(File file) {
        this.f40387a = file;
    }

    @Override // p328l4.InterfaceC9581g
    /* renamed from: a */
    public final Object mo15889a(InterfaceC2717d interfaceC2717d) {
        String str = C3565A.f12929n;
        File file = this.f40387a;
        return new C9587m(new C7790m(C2792A.m5112r(file), AbstractC3594p.f13007a, null, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(AbstractC4000l.m7146w0(file)), EnumC7783f.f31901o);
    }
}
