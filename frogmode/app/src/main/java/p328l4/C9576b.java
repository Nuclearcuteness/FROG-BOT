package p328l4;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.util.Xml;
import android.webkit.MimeTypeMap;
import java.io.InputStream;
import java.util.List;
import org.xmlpull.v1.XmlPullParserException;
import p050F6.AbstractC1147p;
import p093K6.InterfaceC2717d;
import p132P3.C3497e;
import p132P3.C3509q;
import p136P7.AbstractC3580b;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p248c5.AbstractC6537b;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p299i4.C7778a;
import p299i4.C7792o;
import p299i4.C7793p;
import p299i4.EnumC7783f;
import p325l1.AbstractC9563k;
import p333m0.AbstractC10102f;
import p349o.AbstractC10303E;
import p380r4.C10786m;
import p389s4.C10879a;
import p389s4.C10886h;
import p412v4.AbstractC11539e;

/* renamed from: l4.b */
/* loaded from: classes3.dex */
public final class C9576b implements InterfaceC9581g {

    /* renamed from: a */
    public final /* synthetic */ int f40378a;

    /* renamed from: b */
    public final Uri f40379b;

    /* renamed from: c */
    public final C10786m f40380c;

    public /* synthetic */ C9576b(Uri uri, C10786m c10786m, int i8) {
        this.f40378a = i8;
        this.f40379b = uri;
        this.f40380c = c10786m;
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x023a  */
    @Override // p328l4.InterfaceC9581g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo15889a(InterfaceC2717d interfaceC2717d) {
        InputStream openInputStream;
        List<String> pathSegments;
        int size;
        Bundle bundle;
        AssetFileDescriptor openTypedAssetFile;
        Integer m12394L0;
        Drawable drawable;
        Drawable m6497a;
        boolean z8 = true;
        C10786m c10786m = this.f40380c;
        Uri uri = this.f40379b;
        switch (this.f40378a) {
            case 0:
                String m2306R0 = AbstractC1147p.m2306R0(AbstractC1147p.m2296H0(uri.getPathSegments(), 1), "/", null, null, 0, null, null, 62);
                return new C9587m(new C7793p(AbstractC3580b.m6625c(AbstractC3580b.m6633k(c10786m.f45933a.getAssets().open(m2306R0))), new C7778a()), AbstractC11539e.m18814b(MimeTypeMap.getSingleton(), m2306R0), EnumC7783f.f31901o);
            case 1:
                ContentResolver contentResolver = c10786m.f45933a.getContentResolver();
                if (AbstractC5444k.m9023c(uri.getAuthority(), "com.android.contacts") && AbstractC5444k.m9023c(uri.getLastPathSegment(), "display_photo")) {
                    AssetFileDescriptor openAssetFileDescriptor = contentResolver.openAssetFileDescriptor(uri, "r");
                    openInputStream = openAssetFileDescriptor != null ? openAssetFileDescriptor.createInputStream() : null;
                    if (openInputStream == null) {
                        throw new IllegalStateException(("Unable to find a contact photo associated with '" + uri + "'.").toString());
                    }
                } else if (Build.VERSION.SDK_INT >= 29 && AbstractC5444k.m9023c(uri.getAuthority(), "media") && (size = (pathSegments = uri.getPathSegments()).size()) >= 3 && AbstractC5444k.m9023c(pathSegments.get(size - 3), "audio") && AbstractC5444k.m9023c(pathSegments.get(size - 2), "albums")) {
                    C10886h c10886h = c10786m.f45936d;
                    AbstractC10102f abstractC10102f = c10886h.f46293a;
                    C10879a c10879a = abstractC10102f instanceof C10879a ? (C10879a) abstractC10102f : null;
                    if (c10879a != null) {
                        AbstractC10102f abstractC10102f2 = c10886h.f46294b;
                        C10879a c10879a2 = abstractC10102f2 instanceof C10879a ? (C10879a) abstractC10102f2 : null;
                        if (c10879a2 != null) {
                            bundle = new Bundle(1);
                            bundle.putParcelable("android.content.extra.SIZE", new Point(c10879a.f46281j, c10879a2.f46281j));
                            openTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                            openInputStream = openTypedAssetFile != null ? openTypedAssetFile.createInputStream() : null;
                            if (openInputStream == null) {
                                throw new IllegalStateException(("Unable to find a music thumbnail associated with '" + uri + "'.").toString());
                            }
                        }
                    }
                    bundle = null;
                    openTypedAssetFile = contentResolver.openTypedAssetFile(uri, "image/*", bundle, null);
                    if (openTypedAssetFile != null) {
                    }
                    if (openInputStream == null) {
                    }
                } else {
                    openInputStream = contentResolver.openInputStream(uri);
                    if (openInputStream == null) {
                        throw new IllegalStateException(("Unable to open '" + uri + "'.").toString());
                    }
                }
                return new C9587m(new C7793p(AbstractC3580b.m6625c(AbstractC3580b.m6633k(openInputStream)), new C7778a()), contentResolver.getType(uri), EnumC7783f.f31901o);
            default:
                String authority = uri.getAuthority();
                if (authority != null) {
                    String str = AbstractC7049p.m12354c1(authority) ? null : authority;
                    if (str != null) {
                        String str2 = (String) AbstractC1147p.m2308T0(uri.getPathSegments());
                        if (str2 == null || (m12394L0 = AbstractC7056w.m12394L0(str2)) == null) {
                            throw new IllegalStateException("Invalid android.resource URI: " + uri);
                        }
                        int intValue = m12394L0.intValue();
                        Context context = c10786m.f45933a;
                        Resources resources = str.equals(context.getPackageName()) ? context.getResources() : context.getPackageManager().getResourcesForApplication(str);
                        TypedValue typedValue = new TypedValue();
                        resources.getValue(intValue, typedValue, true);
                        CharSequence charSequence = typedValue.string;
                        String m18814b = AbstractC11539e.m18814b(MimeTypeMap.getSingleton(), charSequence.subSequence(AbstractC7049p.m12357f1(charSequence, '/', 0, 6), charSequence.length()).toString());
                        if (!AbstractC5444k.m9023c(m18814b, "text/xml")) {
                            TypedValue typedValue2 = new TypedValue();
                            return new C9587m(new C7793p(AbstractC3580b.m6625c(AbstractC3580b.m6633k(resources.openRawResource(intValue, typedValue2))), new C7792o(typedValue2.density)), m18814b, EnumC7783f.f31901o);
                        }
                        if (str.equals(context.getPackageName())) {
                            drawable = AbstractC6537b.m11485D(context, intValue);
                            if (drawable == null) {
                                throw new IllegalStateException(AbstractC10303E.m16467u(intValue, "Invalid resource ID: ").toString());
                            }
                        } else {
                            XmlResourceParser xml = resources.getXml(intValue);
                            int next = xml.next();
                            while (next != 2 && next != 1) {
                                next = xml.next();
                            }
                            if (next != 2) {
                                throw new XmlPullParserException("No start tag found.");
                            }
                            if (Build.VERSION.SDK_INT < 24) {
                                String name = xml.getName();
                                if (AbstractC5444k.m9023c(name, "vector")) {
                                    m6497a = C3509q.m6502a(resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                                } else if (AbstractC5444k.m9023c(name, "animated-vector")) {
                                    m6497a = C3497e.m6497a(context, resources, xml, Xml.asAttributeSet(xml), context.getTheme());
                                }
                                drawable = m6497a;
                            }
                            Resources.Theme theme = context.getTheme();
                            ThreadLocal threadLocal = AbstractC9563k.f40295a;
                            drawable = resources.getDrawable(intValue, theme);
                            if (drawable == null) {
                                throw new IllegalStateException(AbstractC10303E.m16467u(intValue, "Invalid resource ID: ").toString());
                            }
                        }
                        if (!(drawable instanceof VectorDrawable) && !(drawable instanceof C3509q)) {
                            z8 = false;
                        }
                        if (z8) {
                            drawable = new BitmapDrawable(context.getResources(), AbstractC6513v.m11429x(drawable, c10786m.f45934b, c10786m.f45936d, c10786m.f45937e, c10786m.f45938f));
                        }
                        return new C9578d(drawable, z8, EnumC7783f.f31901o);
                    }
                }
                throw new IllegalStateException("Invalid android.resource URI: " + uri);
        }
    }
}
