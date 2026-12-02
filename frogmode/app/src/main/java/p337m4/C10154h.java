package p337m4;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.List;
import p041E6.C0900B;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p150R4.C3840V2;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p247c4.AbstractC6513v;
import p281g4.C7486c;
import p293h7.AbstractC7635F;
import p293h7.InterfaceC7631D;
import p380r4.C10781h;
import p380r4.C10786m;
import p389s4.C10886h;

/* renamed from: m4.h */
/* loaded from: classes3.dex */
public final class C10154h extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: A */
    public final /* synthetic */ C7486c f43466A;

    /* renamed from: B */
    public final /* synthetic */ C10781h f43467B;

    /* renamed from: q */
    public List f43468q;

    /* renamed from: r */
    public C10786m f43469r;

    /* renamed from: s */
    public int f43470s;

    /* renamed from: t */
    public int f43471t;

    /* renamed from: u */
    public int f43472u;

    /* renamed from: v */
    public /* synthetic */ Object f43473v;

    /* renamed from: w */
    public final /* synthetic */ C10155i f43474w;

    /* renamed from: x */
    public final /* synthetic */ C10147a f43475x;

    /* renamed from: y */
    public final /* synthetic */ C10786m f43476y;

    /* renamed from: z */
    public final /* synthetic */ List f43477z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10154h(C10155i c10155i, C10147a c10147a, C10786m c10786m, List list, C7486c c7486c, C10781h c10781h, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f43474w = c10155i;
        this.f43475x = c10147a;
        this.f43476y = c10786m;
        this.f43477z = list;
        this.f43466A = c7486c;
        this.f43467B = c10781h;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C10154h) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        C10154h c10154h = new C10154h(this.f43474w, this.f43475x, this.f43476y, this.f43477z, this.f43466A, this.f43467B, interfaceC2717d);
        c10154h.f43473v = obj;
        return c10154h;
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x0059, code lost:
    
        if (p050F6.AbstractC1145n.m2262V(p412v4.AbstractC11539e.f49124a, r10) != false) goto L17;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x007a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x018b -> B:5:0x0191). Please report as a decompilation issue!!! */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        C10786m c10786m;
        Bitmap m11429x;
        InterfaceC7631D interfaceC7631D;
        int size;
        List list;
        int i8;
        List list2;
        InterfaceC7631D interfaceC7631D2;
        C10786m c10786m2;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i9 = this.f43472u;
        C10147a c10147a = this.f43475x;
        int i10 = 1;
        C7486c c7486c = this.f43466A;
        if (i9 == 0) {
            AbstractC4759u.m7881Y(obj);
            InterfaceC7631D interfaceC7631D3 = (InterfaceC7631D) this.f43473v;
            Drawable drawable = c10147a.f43409a;
            boolean z8 = drawable instanceof BitmapDrawable;
            c10786m = this.f43476y;
            if (z8) {
                m11429x = ((BitmapDrawable) drawable).getBitmap();
                Bitmap.Config config = m11429x.getConfig();
                if (config == null) {
                    config = Bitmap.Config.ARGB_8888;
                }
            }
            m11429x = AbstractC6513v.m11429x(drawable, c10786m.f45934b, c10786m.f45936d, c10786m.f45937e, c10786m.f45938f);
            c7486c.getClass();
            List list3 = this.f43477z;
            interfaceC7631D = interfaceC7631D3;
            size = list3.size();
            list = list3;
            i8 = 0;
            if (i8 < size) {
            }
        } else {
            if (i9 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i11 = this.f43471t;
            i8 = this.f43470s;
            C10786m c10786m3 = this.f43469r;
            List list4 = this.f43468q;
            InterfaceC7631D interfaceC7631D4 = (InterfaceC7631D) this.f43473v;
            AbstractC4759u.m7881Y(obj);
            int i12 = i11;
            interfaceC7631D = interfaceC7631D4;
            Object createBitmap = obj;
            list = list4;
            c10786m = c10786m3;
            m11429x = (Bitmap) createBitmap;
            AbstractC7635F.m13233n(interfaceC7631D);
            i8++;
            size = i12;
            i10 = 1;
            if (i8 < size) {
                C3840V2 c3840v2 = (C3840V2) list.get(i8);
                C10886h c10886h = c10786m.f45936d;
                this.f43473v = interfaceC7631D;
                this.f43468q = list;
                this.f43469r = c10786m;
                this.f43470s = i8;
                this.f43471t = size;
                this.f43472u = i10;
                c3840v2.getClass();
                if (m11429x.hasAlpha()) {
                    int width = m11429x.getWidth();
                    int height = m11429x.getHeight();
                    C10786m c10786m4 = c10786m;
                    int[] iArr = new int[width];
                    int i13 = width;
                    int i14 = -1;
                    int i15 = 0;
                    int i16 = -1;
                    int i17 = -1;
                    while (i15 < height) {
                        InterfaceC7631D interfaceC7631D5 = interfaceC7631D;
                        C10786m c10786m5 = c10786m4;
                        List list5 = list;
                        int i18 = width;
                        int i19 = height;
                        int i20 = i15;
                        int i21 = size;
                        m11429x.getPixels(iArr, 0, m11429x.getWidth(), 0, i20, m11429x.getWidth(), 1);
                        int i22 = 0;
                        while (true) {
                            if (i22 >= i18) {
                                i22 = -1;
                                break;
                            }
                            if ((iArr[i22] >>> 24) > 16) {
                                break;
                            }
                            i22++;
                        }
                        if (i22 >= 0) {
                            int i23 = i18 - 1;
                            if (i22 <= i23) {
                                while ((iArr[i23] >>> 24) <= 16) {
                                    if (i23 != i22) {
                                        i23--;
                                    }
                                }
                                int i24 = i16 >= 0 ? i20 : i16;
                                if (i22 < i13) {
                                    i13 = i22;
                                }
                                if (i23 > i14) {
                                    i14 = i23;
                                }
                                i17 = i20;
                                i16 = i24;
                            }
                            i23 = i22;
                            if (i16 >= 0) {
                            }
                            if (i22 < i13) {
                            }
                            if (i23 > i14) {
                            }
                            i17 = i20;
                            i16 = i24;
                        }
                        i15 = i20 + 1;
                        width = i18;
                        interfaceC7631D = interfaceC7631D5;
                        c10786m4 = c10786m5;
                        list = list5;
                        size = i21;
                        height = i19;
                    }
                    i12 = size;
                    list2 = list;
                    interfaceC7631D2 = interfaceC7631D;
                    c10786m2 = c10786m4;
                    int[] iArr2 = i16 < 0 ? null : new int[]{i13, i16, i14, i17};
                    if (iArr2 != null) {
                        int i25 = iArr2[0] - 2;
                        if (i25 < 0) {
                            i25 = 0;
                        }
                        int i26 = iArr2[1] - 2;
                        if (i26 < 0) {
                            i26 = 0;
                        }
                        int i27 = iArr2[2] + 2;
                        int width2 = m11429x.getWidth() - 1;
                        if (i27 > width2) {
                            i27 = width2;
                        }
                        int i28 = iArr2[3] + 2;
                        int height2 = m11429x.getHeight() - 1;
                        if (i28 > height2) {
                            i28 = height2;
                        }
                        if (i25 != 0 || i26 != 0 || i27 != m11429x.getWidth() - 1 || i28 != m11429x.getHeight() - 1) {
                            createBitmap = Bitmap.createBitmap(m11429x, i25, i26, (i27 - i25) + 1, (i28 - i26) + 1);
                            AbstractC5444k.m9027g(createBitmap, "createBitmap(...)");
                            if (createBitmap != enumC2975a) {
                                return enumC2975a;
                            }
                            interfaceC7631D = interfaceC7631D2;
                            c10786m = c10786m2;
                            list = list2;
                            m11429x = (Bitmap) createBitmap;
                            AbstractC7635F.m13233n(interfaceC7631D);
                            i8++;
                            size = i12;
                            i10 = 1;
                            if (i8 < size) {
                                c7486c.getClass();
                                return new C10147a(new BitmapDrawable(this.f43467B.f45905a.getResources(), m11429x), c10147a.f43410b, c10147a.f43411c, c10147a.f43412d);
                            }
                        }
                    }
                } else {
                    i12 = size;
                    c10786m2 = c10786m;
                    list2 = list;
                    interfaceC7631D2 = interfaceC7631D;
                }
                createBitmap = m11429x;
                if (createBitmap != enumC2975a) {
                }
            }
        }
    }
}
