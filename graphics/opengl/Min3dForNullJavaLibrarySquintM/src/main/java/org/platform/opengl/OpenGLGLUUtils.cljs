;; Generated Code Do Not Modify
;; package org.platform.opengl

(ns OpenGLGLUUtils (:require-macros [JR]))

(JR/register 'OpenGLGLUUtils nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OpenGLGLUUtils/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'OpenGLGLUUtils)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OpenGLGLUUtils/jstatic_instance)))

    
(defn jm_makeByteBuffer_2 [this p_bmp p_flip]
  (let [ l_bmp (volatile! p_bmp) l_flip (volatile! p_flip)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLUUtils :jm_makeByteBuffer_2 "Lorg/allbinary/graphics/OpenGLBitmap;Z" 'jm_makeByteBuffer_2)

    
(defn jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_image_opengles_OpenGLESImage_IZ [this p_gl p_glVersion p_target p_level p_generateMipMap p_openGLESImage p_border p_flip]
  (let [ l_gl (volatile! p_gl) l_glVersion (volatile! p_glVersion) l_target (volatile! p_target) l_level (volatile! p_level) l_generateMipMap (volatile! p_generateMipMap) l_openGLESImage (volatile! p_openGLESImage) l_border (volatile! p_border) l_flip (volatile! p_flip)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLUUtils :jm_texImage2D_8 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;IIZLorg/allbinary/image/opengles/OpenGLESImage;IZ" 'jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_image_opengles_OpenGLESImage_IZ)

(declare jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_image_opengles_OpenGLESImage_IZ jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_graphics_OpenGLBitmap_IZ)
(defn jm_texImage2D_8 [& jargs]
  (JR/overload "jm_texImage2D_8" [["Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;IIZLorg/allbinary/image/opengles/OpenGLESImage;IZ" jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_image_opengles_OpenGLESImage_IZ]["Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;IIZLorg/allbinary/graphics/OpenGLBitmap;IZ" jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_graphics_OpenGLBitmap_IZ]] (rest jargs) jargs))

    
(defn jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_graphics_OpenGLBitmap_IZ [this p_gl p_glVersion p_target p_level p_generateMipMap p_bitmap p_border p_flip]
  (let [ l_gl (volatile! p_gl) l_glVersion (volatile! p_glVersion) l_target (volatile! p_target) l_level (volatile! p_level) l_generateMipMap (volatile! p_generateMipMap) l_bitmap (volatile! p_bitmap) l_border (volatile! p_border) l_flip (volatile! p_flip)]
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))
(JR/signature 'OpenGLGLUUtils :jm_texImage2D_8 "Ljavax/microedition/khronos/opengles/GL10;Ljava/lang/String;IIZLorg/allbinary/graphics/OpenGLBitmap;IZ" 'jm_texImage2D_8_oLjavax_microedition_khronos_opengles_GL10_Ljava_lang_String_IIZLorg_allbinary_graphics_OpenGLBitmap_IZ)



