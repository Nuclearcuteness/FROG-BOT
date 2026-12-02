package p300i5;

import android.content.Context;
import android.net.Uri;
import com.anilili.data.model.SubtitleItem;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Set;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p125O4.AbstractC3452u1;
import p125O4.C3363c;
import p152R6.AbstractC4000l;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5439f;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7034a;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;

/* renamed from: i5.t5 */
/* loaded from: classes3.dex */
public final class C8236t5 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public final /* synthetic */ Context f35344q;

    /* renamed from: r */
    public final /* synthetic */ Uri f35345r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8236t5(Context context, Uri uri, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f35344q = context;
        this.f35345r = uri;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C8236t5) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C8236t5(this.f35344q, this.f35345r, interfaceC2717d);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    public final Object mo5p(Object obj) {
        Long l8;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        AbstractC4759u.m7881Y(obj);
        Set set = AbstractC3452u1.f12464a;
        Context context = this.f35344q;
        AbstractC5444k.m9028h(context, "context");
        Uri uri = this.f35345r;
        AbstractC5444k.m9028h(uri, "uri");
        String m6243b = AbstractC3452u1.m6243b(context, uri);
        if (AbstractC7049p.m12354c1(m6243b)) {
            m6243b = "subtitle";
        }
        String m6244c = AbstractC3452u1.m6244c(context, uri, "_size");
        if (m6244c == null || (l8 = AbstractC7056w.m12395M0(m6244c)) == null || l8.longValue() < 0) {
            l8 = null;
        }
        if (l8 != null && l8.longValue() > 8388608) {
            throw new IOException("Subtitle files must be smaller than 8 MB.");
        }
        String m6248g = AbstractC3452u1.m6248g(m6243b, context.getContentResolver().getType(uri));
        if (m6248g == null) {
            throw new IOException("Choose an SRT, VTT, ASS, SSA, TTML, or XML subtitle file.");
        }
        InputStream openInputStream = context.getContentResolver().openInputStream(uri);
        if (openInputStream == null) {
            throw new IOException("The selected subtitle file could not be opened.");
        }
        try {
            byte[] m6245d = AbstractC3452u1.m6245d(openInputStream);
            openInputStream.close();
            File m6246e = AbstractC3452u1.m6246e(context, m6243b, m6248g);
            AbstractC4000l.m7140B0(m6246e, AbstractC3452u1.m6242a(null, m6245d), AbstractC7034a.f28352a);
            String uri2 = Uri.fromFile(m6246e).toString();
            AbstractC5444k.m9027g(uri2, "toString(...)");
            return new C3363c(new SubtitleItem(uri2, "Imported · ".concat(m6243b), "und", m6248g, (String) null, (Map) null, 48, (AbstractC5439f) null), null);
        } finally {
        }
    }
}
