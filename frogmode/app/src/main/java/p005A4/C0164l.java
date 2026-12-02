package p005A4;

import java.io.File;
import java.io.FileFilter;
import p152R6.AbstractC4000l;
import p195W6.AbstractC5444k;
import p266e7.AbstractC7056w;

/* renamed from: A4.l */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0164l implements FileFilter {

    /* renamed from: a */
    public final /* synthetic */ int f587a;

    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        switch (this.f587a) {
            case 0:
                if (!file.isFile()) {
                    return false;
                }
                String name = file.getName();
                AbstractC5444k.m9027g(name, "getName(...)");
                return AbstractC7056w.m12383A0(name, ".json", false);
            default:
                AbstractC5444k.m9025e(file);
                return AbstractC4000l.m7146w0(file).equals("cache");
        }
    }
}
