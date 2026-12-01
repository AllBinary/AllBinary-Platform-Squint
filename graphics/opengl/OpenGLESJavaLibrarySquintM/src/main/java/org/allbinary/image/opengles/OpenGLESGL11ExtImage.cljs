;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.image.opengles

;;Many devices don't support this even though it is supposed to
(ns OpenGLESGL11ExtImage (:require-macros [JR]))

(JR/register 'OpenGLESGL11ExtImage 'OpenGLESImage '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :a 0)
  (JR/fdefault this :rectangle nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_image p_bitmapFactory p_textureFactory]
  (let [ l_image (volatile! p_image) l_bitmapFactory (volatile! p_bitmapFactory) l_textureFactory (volatile! p_textureFactory)]
        (OpenGLESImage/jinit_3 this @l_image @l_bitmapFactory @l_textureFactory) (jinitfields this)
        (JR/invoke this :jm_onDisplayChangeEvent_1 (JR/fget (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :displayChangeEvent))
        (JR/fset this :rectangle (JR/afrom "INT" 1 [0 (JR/invoke this :jm_getHeight_0) (JR/invoke this :jm_getWidth_0) (int (JR/unchecked-negate (JR/c2i (JR/invoke this :jm_getHeight_0))))])))
  this)

(defn jnew_3 [p_image p_bitmapFactory p_textureFactory ]
  (let [o (JR/alloc 'OpenGLESGL11ExtImage)] (jinit_3 o p_image p_bitmapFactory p_textureFactory) o))

    
(defn jm_onDisplayChangeEvent_1 [this p_displayChangeEvent]
  (let [ l_displayChangeEvent (volatile! p_displayChangeEvent) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "onResize")
            (JR/fset this :a (int (JR/unchecked-subtract (JR/invoke (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :jm_getLastHeight_0) (JR/invoke this :jm_getHeight_0)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "onResize" @l_e)) :else (throw jt)))))))
(JR/signature 'OpenGLESGL11ExtImage :jm_onDisplayChangeEvent_1 "Lorg/allbinary/graphics/displayable/event/DisplayChangeEvent;" 'jm_onDisplayChangeEvent_1)

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_gl11 (volatile! nil)]
        (JR/invoke this :jm_onDisplayChangeEvent_1 (JR/fget (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :displayChangeEvent))
        (vreset! l_gl11 @l_gl)
        (if (JR/invoke-super 'OpenGLESImage this :jm_initTexture_1 @l_gl11)
            (do
            (JR/invoke (JR/fget this :textureFactory) :jm_load_6 @l_gl11 (JR/sget 'GL10 "GL_TEXTURE_2D") 0 this 0 true)
            (JR/invoke @l_gl11 :jm_glTexParameteriv_4 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/sget 'GL11Ext "GL_TEXTURE_CROP_RECT_OES") (JR/fget this :rectangle) 0)
            (JR/invoke @l_gl11 :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/invoke (JR/scall 'OpenGLLogUtil :jm_getInstance_0) :jm_logError_2 @l_gl11 this)))))
(JR/signature 'OpenGLESGL11ExtImage :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_draw_4 [this p_gl p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_gl11Ext (volatile! nil)]
        (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
        (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget this :openGLESImageProperties) :textureID))
        (vreset! l_gl11Ext @l_gl)
        (JR/invoke @l_gl11Ext :jm_glDrawTexfOES_5 (JR/f32 @l_x) (JR/f32 (int (JR/unchecked-subtract (JR/fget this :a) @l_y))) (JR/f32 @l_z) (JR/f32 (JR/invoke this :jm_getWidth_0)) (JR/f32 (JR/invoke this :jm_getHeight_0)))
        (JR/invoke @l_gl :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))))
(JR/signature 'OpenGLESGL11ExtImage :jm_draw_4 "Ljavax/microedition/khronos/opengles/GL10;III" 'jm_draw_4)



