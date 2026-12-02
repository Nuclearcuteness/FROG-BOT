package p078J;

import android.view.KeyEvent;
import p020C2.C0445e;
import p333m0.AbstractC10108l;
import p442z0.AbstractC12295c;
import p442z0.C12293a;

/* renamed from: J.a0 */
/* loaded from: classes3.dex */
public final class C1846a0 {

    /* renamed from: a */
    public final /* synthetic */ int f6604a;

    public /* synthetic */ C1846a0(int i8) {
        this.f6604a = i8;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01ae A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int m3897a(KeyEvent keyEvent) {
        int i8;
        int i9 = 20;
        switch (this.f6604a) {
            case 0:
                int i10 = C1848b0.f6608t;
                if (!keyEvent.isCtrlPressed() || !keyEvent.isShiftPressed()) {
                    if (keyEvent.isCtrlPressed()) {
                        long m19544u = AbstractC12295c.m19544u(keyEvent);
                        if (!(C12293a.m19504a(m19544u, AbstractC1880r0.f6754b) ? true : C12293a.m19504a(m19544u, AbstractC1880r0.f6769q))) {
                            if (!C12293a.m19504a(m19544u, AbstractC1880r0.f6756d)) {
                                if (!C12293a.m19504a(m19544u, AbstractC1880r0.f6758f)) {
                                    if (C12293a.m19504a(m19544u, AbstractC1880r0.f6753a)) {
                                        return 26;
                                    }
                                    if (!C12293a.m19504a(m19544u, AbstractC1880r0.f6757e)) {
                                        return C12293a.m19504a(m19544u, AbstractC1880r0.f6759g) ? 46 : 0;
                                    }
                                    return 47;
                                }
                                return 19;
                            }
                            return 18;
                        }
                        return 17;
                    }
                    if (!keyEvent.isCtrlPressed()) {
                        if (!keyEvent.isShiftPressed()) {
                            long m16107J = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6761i)) {
                                return 1;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6762j)) {
                                return 2;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6763k)) {
                                return 11;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6764l)) {
                                return 12;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6765m)) {
                                return 13;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6766n)) {
                                return 14;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6767o)) {
                                return 7;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6768p)) {
                                return 8;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6770r)) {
                                return 44;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6771s)) {
                                return 20;
                            }
                            if (C12293a.m19504a(m16107J, AbstractC1880r0.f6772t)) {
                                return 21;
                            }
                            if (!C12293a.m19504a(m16107J, AbstractC1880r0.f6773u)) {
                                if (!C12293a.m19504a(m16107J, AbstractC1880r0.f6774v)) {
                                    if (!C12293a.m19504a(m16107J, AbstractC1880r0.f6775w)) {
                                        if (C12293a.m19504a(m16107J, AbstractC1880r0.f6776x)) {
                                            return 45;
                                        }
                                    }
                                    return 17;
                                }
                                return 19;
                            }
                            return 18;
                        }
                        long m16107J2 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6761i)) {
                            return 27;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6762j)) {
                            return 28;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6763k)) {
                            return 29;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6764l)) {
                            return 30;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6765m)) {
                            return 31;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6766n)) {
                            return 32;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6767o)) {
                            return 39;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6768p)) {
                            return 40;
                        }
                        if (C12293a.m19504a(m16107J2, AbstractC1880r0.f6769q)) {
                            return 18;
                        }
                    }
                }
                if (C12293a.m19504a(AbstractC10108l.m16107J(keyEvent.getKeyCode()), AbstractC1880r0.f6759g)) {
                    return 47;
                }
                break;
            default:
                if (keyEvent.isShiftPressed() && keyEvent.isAltPressed()) {
                    long m16107J3 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                    if (C12293a.m19504a(m16107J3, AbstractC1880r0.f6761i)) {
                        i8 = 41;
                    } else if (C12293a.m19504a(m16107J3, AbstractC1880r0.f6762j)) {
                        i8 = 42;
                    } else if (C12293a.m19504a(m16107J3, AbstractC1880r0.f6763k)) {
                        i8 = 33;
                    } else {
                        if (C12293a.m19504a(m16107J3, AbstractC1880r0.f6764l)) {
                            i8 = 34;
                        }
                        i8 = 0;
                    }
                } else {
                    if (keyEvent.isAltPressed()) {
                        long m16107J4 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                        if (C12293a.m19504a(m16107J4, AbstractC1880r0.f6761i)) {
                            i8 = 9;
                        } else if (C12293a.m19504a(m16107J4, AbstractC1880r0.f6762j)) {
                            i8 = 10;
                        } else if (C12293a.m19504a(m16107J4, AbstractC1880r0.f6763k)) {
                            i8 = 15;
                        } else if (C12293a.m19504a(m16107J4, AbstractC1880r0.f6764l)) {
                            i8 = 16;
                        }
                    }
                    i8 = 0;
                }
                if (i8 != 0) {
                    return i8;
                }
                C0445e c0445e = AbstractC1850c0.f6611a;
                c0445e.getClass();
                if (keyEvent.isShiftPressed() && keyEvent.isCtrlPressed()) {
                    long m16107J5 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                    if (C12293a.m19504a(m16107J5, AbstractC1880r0.f6761i)) {
                        i9 = 35;
                    } else if (C12293a.m19504a(m16107J5, AbstractC1880r0.f6762j)) {
                        i9 = 36;
                    } else if (C12293a.m19504a(m16107J5, AbstractC1880r0.f6763k)) {
                        i9 = 38;
                    } else {
                        if (C12293a.m19504a(m16107J5, AbstractC1880r0.f6764l)) {
                            i9 = 37;
                        }
                        i9 = 0;
                    }
                } else if (keyEvent.isCtrlPressed()) {
                    long m16107J6 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                    if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6761i)) {
                        i9 = 4;
                    } else if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6762j)) {
                        i9 = 3;
                    } else if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6763k)) {
                        i9 = 6;
                    } else if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6764l)) {
                        i9 = 5;
                    } else if (!C12293a.m19504a(m16107J6, AbstractC1880r0.f6755c)) {
                        if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6772t)) {
                            i9 = 23;
                        } else if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6771s)) {
                            i9 = 22;
                        } else {
                            if (C12293a.m19504a(m16107J6, AbstractC1880r0.f6760h)) {
                                i9 = 43;
                            }
                            i9 = 0;
                        }
                    }
                } else if (keyEvent.isShiftPressed()) {
                    long m16107J7 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                    if (C12293a.m19504a(m16107J7, AbstractC1880r0.f6767o)) {
                        i9 = 41;
                    } else {
                        if (C12293a.m19504a(m16107J7, AbstractC1880r0.f6768p)) {
                            i9 = 42;
                        }
                        i9 = 0;
                    }
                } else {
                    if (keyEvent.isAltPressed()) {
                        long m16107J8 = AbstractC10108l.m16107J(keyEvent.getKeyCode());
                        if (C12293a.m19504a(m16107J8, AbstractC1880r0.f6771s)) {
                            i9 = 24;
                        } else if (C12293a.m19504a(m16107J8, AbstractC1880r0.f6772t)) {
                            i9 = 25;
                        }
                    }
                    i9 = 0;
                }
                return i9 == 0 ? ((C1846a0) c0445e.f1553n).m3897a(keyEvent) : i9;
        }
    }
}
