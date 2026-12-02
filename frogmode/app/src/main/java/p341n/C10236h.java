package p341n;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;
import p248c5.AbstractC6537b;
import p294i.AbstractC7721a;
import p349o.ActionProviderVisibilityListenerC10320p;
import p349o.MenuC10317m;
import p358p.AbstractC10464l0;

/* renamed from: n.h */
/* loaded from: classes3.dex */
public final class C10236h extends MenuInflater {

    /* renamed from: e */
    public static final Class[] f43670e;

    /* renamed from: f */
    public static final Class[] f43671f;

    /* renamed from: a */
    public final Object[] f43672a;

    /* renamed from: b */
    public final Object[] f43673b;

    /* renamed from: c */
    public final Context f43674c;

    /* renamed from: d */
    public Object f43675d;

    static {
        Class[] clsArr = {Context.class};
        f43670e = clsArr;
        f43671f = clsArr;
    }

    public C10236h(Context context) {
        super(context);
        this.f43674c = context;
        Object[] objArr = {context};
        this.f43672a = objArr;
        this.f43673b = objArr;
    }

    /* renamed from: a */
    public static Object m16346a(Object obj) {
        return obj instanceof Activity ? obj : obj instanceof ContextWrapper ? m16346a(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* renamed from: b */
    public final void m16347b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) {
        ?? r42;
        int i8;
        XmlResourceParser xmlResourceParser2;
        ColorStateList colorStateList;
        int resourceId;
        C10235g c10235g = new C10235g(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r42 = 1;
            i8 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z8 = false;
        boolean z9 = false;
        String str = null;
        while (!z8) {
            if (eventType == r42) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i8) {
                if (eventType == 3) {
                    String name2 = xmlResourceParser.getName();
                    if (z9 && name2.equals(str)) {
                        xmlResourceParser2 = xmlResourceParser;
                        z9 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        c10235g.f43645b = 0;
                        c10235g.f43646c = 0;
                        c10235g.f43647d = 0;
                        c10235g.f43648e = 0;
                        c10235g.f43649f = r42;
                        c10235g.f43650g = r42;
                    } else if (name2.equals("item")) {
                        if (!c10235g.f43651h) {
                            ActionProviderVisibilityListenerC10320p actionProviderVisibilityListenerC10320p = c10235g.f43669z;
                            if (actionProviderVisibilityListenerC10320p == null || !actionProviderVisibilityListenerC10320p.f44105b.hasSubMenu()) {
                                c10235g.f43651h = r42;
                                c10235g.m16345b(c10235g.f43644a.add(c10235g.f43645b, c10235g.f43652i, c10235g.f43653j, c10235g.f43654k));
                            } else {
                                c10235g.f43651h = r42;
                                c10235g.m16345b(c10235g.f43644a.addSubMenu(c10235g.f43645b, c10235g.f43652i, c10235g.f43653j, c10235g.f43654k).getItem());
                            }
                        }
                    } else if (name2.equals("menu")) {
                        xmlResourceParser2 = xmlResourceParser;
                        z8 = true;
                    }
                    eventType = xmlResourceParser2.next();
                    r42 = 1;
                    i8 = 2;
                }
                xmlResourceParser2 = xmlResourceParser;
            } else {
                if (!z9) {
                    String name3 = xmlResourceParser.getName();
                    boolean equals = name3.equals("group");
                    C10236h c10236h = c10235g.f43643E;
                    if (equals) {
                        TypedArray obtainStyledAttributes = c10236h.f43674c.obtainStyledAttributes(attributeSet, AbstractC7721a.f31582p);
                        c10235g.f43645b = obtainStyledAttributes.getResourceId(r42, 0);
                        c10235g.f43646c = obtainStyledAttributes.getInt(3, 0);
                        c10235g.f43647d = obtainStyledAttributes.getInt(4, 0);
                        c10235g.f43648e = obtainStyledAttributes.getInt(5, 0);
                        c10235g.f43649f = obtainStyledAttributes.getBoolean(2, r42);
                        c10235g.f43650g = obtainStyledAttributes.getBoolean(0, r42);
                        obtainStyledAttributes.recycle();
                    } else if (name3.equals("item")) {
                        Context context = c10236h.f43674c;
                        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, AbstractC7721a.f31583q);
                        c10235g.f43652i = obtainStyledAttributes2.getResourceId(2, 0);
                        c10235g.f43653j = (obtainStyledAttributes2.getInt(5, c10235g.f43646c) & (-65536)) | (obtainStyledAttributes2.getInt(6, c10235g.f43647d) & 65535);
                        c10235g.f43654k = obtainStyledAttributes2.getText(7);
                        c10235g.f43655l = obtainStyledAttributes2.getText(8);
                        c10235g.f43656m = obtainStyledAttributes2.getResourceId(0, 0);
                        String string = obtainStyledAttributes2.getString(9);
                        c10235g.f43657n = string == null ? (char) 0 : string.charAt(0);
                        c10235g.f43658o = obtainStyledAttributes2.getInt(16, 4096);
                        String string2 = obtainStyledAttributes2.getString(10);
                        c10235g.f43659p = string2 == null ? (char) 0 : string2.charAt(0);
                        c10235g.f43660q = obtainStyledAttributes2.getInt(20, 4096);
                        if (obtainStyledAttributes2.hasValue(11)) {
                            c10235g.f43661r = obtainStyledAttributes2.getBoolean(11, false) ? 1 : 0;
                        } else {
                            c10235g.f43661r = c10235g.f43648e;
                        }
                        c10235g.f43662s = obtainStyledAttributes2.getBoolean(3, false);
                        c10235g.f43663t = obtainStyledAttributes2.getBoolean(4, c10235g.f43649f);
                        c10235g.f43664u = obtainStyledAttributes2.getBoolean(1, c10235g.f43650g);
                        c10235g.f43665v = obtainStyledAttributes2.getInt(21, -1);
                        c10235g.f43668y = obtainStyledAttributes2.getString(12);
                        c10235g.f43666w = obtainStyledAttributes2.getResourceId(13, 0);
                        c10235g.f43667x = obtainStyledAttributes2.getString(15);
                        String string3 = obtainStyledAttributes2.getString(14);
                        boolean z10 = string3 != null;
                        if (z10 && c10235g.f43666w == 0 && c10235g.f43667x == null) {
                            c10235g.f43669z = (ActionProviderVisibilityListenerC10320p) c10235g.m16344a(string3, f43671f, c10236h.f43673b);
                        } else {
                            if (z10) {
                                Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                            }
                            c10235g.f43669z = null;
                        }
                        c10235g.f43639A = obtainStyledAttributes2.getText(17);
                        c10235g.f43640B = obtainStyledAttributes2.getText(22);
                        if (obtainStyledAttributes2.hasValue(19)) {
                            c10235g.f43642D = AbstractC10464l0.m16777b(obtainStyledAttributes2.getInt(19, -1), c10235g.f43642D);
                        } else {
                            c10235g.f43642D = null;
                        }
                        if (obtainStyledAttributes2.hasValue(18)) {
                            if (!obtainStyledAttributes2.hasValue(18) || (resourceId = obtainStyledAttributes2.getResourceId(18, 0)) == 0 || (colorStateList = AbstractC6537b.m11484C(context, resourceId)) == null) {
                                colorStateList = obtainStyledAttributes2.getColorStateList(18);
                            }
                            c10235g.f43641C = colorStateList;
                        } else {
                            c10235g.f43641C = null;
                        }
                        obtainStyledAttributes2.recycle();
                        c10235g.f43651h = false;
                        xmlResourceParser2 = xmlResourceParser;
                    } else {
                        if (name3.equals("menu")) {
                            c10235g.f43651h = true;
                            SubMenu addSubMenu = c10235g.f43644a.addSubMenu(c10235g.f43645b, c10235g.f43652i, c10235g.f43653j, c10235g.f43654k);
                            c10235g.m16345b(addSubMenu.getItem());
                            xmlResourceParser2 = xmlResourceParser;
                            m16347b(xmlResourceParser2, attributeSet, addSubMenu);
                        } else {
                            xmlResourceParser2 = xmlResourceParser;
                            str = name3;
                            z9 = true;
                        }
                        eventType = xmlResourceParser2.next();
                        r42 = 1;
                        i8 = 2;
                    }
                }
                xmlResourceParser2 = xmlResourceParser;
            }
            eventType = xmlResourceParser2.next();
            r42 = 1;
            i8 = 2;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i8, Menu menu) {
        if (!(menu instanceof MenuC10317m)) {
            super.inflate(i8, menu);
            return;
        }
        XmlResourceParser xmlResourceParser = null;
        boolean z8 = false;
        try {
            try {
                xmlResourceParser = this.f43674c.getResources().getLayout(i8);
                AttributeSet asAttributeSet = Xml.asAttributeSet(xmlResourceParser);
                if (menu instanceof MenuC10317m) {
                    MenuC10317m menuC10317m = (MenuC10317m) menu;
                    if (!menuC10317m.f44063p) {
                        menuC10317m.m16511w();
                        z8 = true;
                    }
                }
                m16347b(xmlResourceParser, asAttributeSet, menu);
                if (z8) {
                    ((MenuC10317m) menu).m16510v();
                }
                xmlResourceParser.close();
            } catch (IOException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            } catch (XmlPullParserException e8) {
                throw new InflateException("Error inflating menu XML", e8);
            }
        } catch (Throwable th) {
            if (z8) {
                ((MenuC10317m) menu).m16510v();
            }
            if (xmlResourceParser != null) {
                xmlResourceParser.close();
            }
            throw th;
        }
    }
}
