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

(ns OpenGLESGL10Image (:require-macros [JR]))

(JR/register 'OpenGLESGL10Image 'OpenGLESImage '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :textureVertexFloatBuffer nil)
  (JR/fdefault this :realOpenGLESImageDraw nil)
  (JR/fdefault this :openGLESImageDraw nil)
    (JR/fset this :textureVertexFloatBuffer (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 2)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0))
    (JR/fset this :realOpenGLESImageDraw (let [ l_glUtil (volatile! (JR/scall 'GLUtil :jm_getInstance_0)) l_displayInfoSingleton (volatile! (JR/scall 'DisplayInfoSingleton :jm_getInstance_0)) l_textureVertexFloatBuffer (volatile! (JR/fget (JR/enclosing this 'OpenGLESGL10Image) :textureVertexFloatBuffer)) l_regionTextureRectangleFloatArray (volatile! (JR/anew "FLOAT" 1 8)) l_regionTextureVertexFloatBuffer (volatile! (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 2)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0)) l_regionRectangleFloatArray (volatile! (JR/afrom "FLOAT" 1 [0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0])) l_regionRectangleVertexFloatBuffer (volatile! (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 3)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0)) l_openGLESImageProperties (volatile! (JR/fget (JR/enclosing this 'OpenGLESGL10Image) :openGLESImageProperties))] (JR/anon 'OpenGLESImageDraw this {
        :jm_drawRegion_9 (fn [jthis p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z] (let [ l_gl (volatile! p_gl) l_viewHeight (volatile! p_viewHeight) l_x_src (volatile! p_x_src) l_y_src (volatile! p_y_src) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_imageWidth (volatile! nil) l_imageHeight (volatile! nil) l_u_center (volatile! nil) l_v_center (volatile! nil) l_imageProcessor (volatile! nil)]
            (vreset! l_imageWidth (JR/invoke (JR/enclosing jthis 'OpenGLESGL10Image) :jm_getWidth_0))
            (vreset! l_imageHeight (JR/invoke (JR/enclosing jthis 'OpenGLESGL10Image) :jm_getHeight_0))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 7 (JR/f32 @l_viewHeight))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 1 (- (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 7) @l_height))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 3 @l_width)
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 4 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 1))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 9 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 3))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 10 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 7))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 0 (JR/div @l_x_src @l_imageWidth))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 1 (JR/div (JR/add @l_y_src @l_height) @l_imageHeight))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 2 (JR/div (JR/add @l_x_src @l_width) @l_imageWidth))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 3 (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 1))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 4 (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 0))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 5 (JR/div @l_y_src @l_imageHeight))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 6 (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 2))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 7 (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 5))
            (vreset! l_u_center (/ (double (JR/add (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 0) (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 2))) 2.0))
            (vreset! l_v_center (/ (double (JR/add (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 5) (JR/aget* (JR/fget jthis :regionTextureRectangleFloatArray) 1))) 2.0))
            (JR/invoke (JR/fget jthis :glUtil) :jm_rotateUVs_4 (JR/fget jthis :regionTextureRectangleFloatArray) (JR/f32 (int (JR/unchecked-negate (JR/c2i (JR/fget (JR/fget jthis :openGLESImageProperties) :angle))))) @l_u_center @l_v_center)
            (JR/invoke @l_gl :jm_glPushMatrix_0)
            (vreset! l_imageProcessor (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :imageProcessor))
            (JR/invoke (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :openGLESImageTranslate) :jm_translate_4 @l_gl (JR/enclosing jthis 'OpenGLESGL10Image) (JR/f32 @l_x) (JR/f32 (- @l_y)))
            (JR/invoke @l_imageProcessor :jm_scale_3 @l_gl (JR/fget (JR/fget jthis :openGLESImageProperties) :scaleX) (JR/fget (JR/fget jthis :openGLESImageProperties) :scaleY))
            (JR/invoke @l_imageProcessor :jm_colorMask_5 @l_gl (JR/fget (JR/fget jthis :openGLESImageProperties) :redf) (JR/fget (JR/fget jthis :openGLESImageProperties) :greenf) (JR/fget (JR/fget jthis :openGLESImageProperties) :bluef) (JR/fget (JR/fget jthis :openGLESImageProperties) :alphaf))
            (JR/invoke (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :openGLESImageTranslate) :jm_translate2_2 @l_gl (JR/enclosing jthis 'OpenGLESGL10Image))
            (JR/invoke (JR/fget jthis :regionRectangleVertexFloatBuffer) :jm_put_1 (JR/fget jthis :regionRectangleFloatArray))
            (JR/invoke (JR/fget jthis :glUtil) :jm_position_2 (JR/fget jthis :regionRectangleVertexFloatBuffer) 0)
            (JR/invoke @l_gl :jm_glVertexPointer_4 3 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget jthis :regionRectangleVertexFloatBuffer))
            (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
            (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget jthis :openGLESImageProperties) :textureID))
            (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
            (JR/invoke (JR/fget jthis :regionTextureVertexFloatBuffer) :jm_put_1 (JR/fget jthis :regionTextureRectangleFloatArray))
            (JR/invoke (JR/fget jthis :glUtil) :jm_position_2 (JR/fget jthis :regionTextureVertexFloatBuffer) 0)
            (JR/invoke @l_gl :jm_glTexCoordPointer_4 2 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget jthis :regionTextureVertexFloatBuffer))
            (JR/invoke @l_gl :jm_glDrawArrays_3 (JR/sget 'GL10 "GL_TRIANGLE_STRIP") 0 4)
            (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
            (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
            (JR/invoke @l_gl :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/invoke @l_gl :jm_glPopMatrix_0)))
        :jm_draw_4 (fn [jthis p_gl p_x p_y p_z] (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_width (volatile! nil) l_height (volatile! nil) l_imageProcessor (volatile! nil)]
            (vreset! l_width (JR/invoke (JR/enclosing jthis 'OpenGLESGL10Image) :jm_getWidth_0))
            (vreset! l_height (JR/invoke (JR/enclosing jthis 'OpenGLESGL10Image) :jm_getHeight_0))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 7 (JR/f32 (JR/invoke (JR/fget jthis :displayInfoSingleton) :jm_getLastHeight_0)))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 1 (- (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 7) @l_height))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 3 (JR/f32 @l_width))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 4 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 1))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 9 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 3))
            (JR/aset* (JR/fget jthis :regionRectangleFloatArray) 10 (JR/aget* (JR/fget jthis :regionRectangleFloatArray) 7))
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 0 0.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 1 1.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 2 1.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 3 1.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 4 0.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 5 0.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 6 1.0)
            (JR/aset* (JR/fget jthis :regionTextureRectangleFloatArray) 7 0.0)
            (JR/invoke @l_gl :jm_glPushMatrix_0)
            (JR/invoke (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :openGLESImageTranslate) :jm_translate_4 @l_gl (JR/enclosing jthis 'OpenGLESGL10Image) (JR/f32 @l_x) (JR/f32 (- @l_y)))
            (vreset! l_imageProcessor (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :imageProcessor))
            (JR/invoke @l_imageProcessor :jm_scale_3 @l_gl (JR/fget (JR/fget jthis :openGLESImageProperties) :scaleX) (JR/fget (JR/fget jthis :openGLESImageProperties) :scaleY))
            (JR/invoke @l_imageProcessor :jm_colorMask_5 @l_gl (JR/fget (JR/fget jthis :openGLESImageProperties) :redf) (JR/fget (JR/fget jthis :openGLESImageProperties) :greenf) (JR/fget (JR/fget jthis :openGLESImageProperties) :bluef) (JR/fget (JR/fget jthis :openGLESImageProperties) :alphaf))
            (JR/invoke (JR/fget (JR/enclosing jthis 'OpenGLESGL10Image) :openGLESImageTranslate) :jm_translate2_2 @l_gl (JR/enclosing jthis 'OpenGLESGL10Image))
            (JR/invoke (JR/fget jthis :regionRectangleVertexFloatBuffer) :jm_put_1 (JR/fget jthis :regionRectangleFloatArray))
            (JR/invoke (JR/fget jthis :glUtil) :jm_position_2 (JR/fget jthis :regionRectangleVertexFloatBuffer) 0)
            (JR/invoke @l_gl :jm_glVertexPointer_4 3 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget jthis :regionRectangleVertexFloatBuffer))
            (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
            (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget jthis :openGLESImageProperties) :textureID))
            (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
            (JR/invoke (JR/fget jthis :glUtil) :jm_rotateUVs_4 (JR/fget jthis :regionTextureRectangleFloatArray) (JR/f32 (int (JR/unchecked-negate (JR/c2i (JR/fget (JR/fget jthis :openGLESImageProperties) :angle))))) 0.5 0.5)
            (JR/invoke (JR/fget jthis :glUtil) :jm_position_2 (JR/fget jthis :textureVertexFloatBuffer) 0)
            (JR/invoke (JR/fget jthis :textureVertexFloatBuffer) :jm_put_1 (JR/fget jthis :regionTextureRectangleFloatArray))
            (JR/invoke (JR/fget jthis :glUtil) :jm_position_2 (JR/fget jthis :textureVertexFloatBuffer) 0)
            (JR/invoke @l_gl :jm_glTexCoordPointer_4 2 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget jthis :textureVertexFloatBuffer))
            (JR/invoke @l_gl :jm_glDrawArrays_3 (JR/sget 'GL10 "GL_TRIANGLE_STRIP") 0 4)
            (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
            (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
            (JR/invoke @l_gl :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/invoke @l_gl :jm_glPopMatrix_0)))} [])))
    (JR/fset this :openGLESImageDraw (JR/scall 'OpenGLESImageDraw :jm_getInstance_0))
  this)

    
(defn jinit_3 [this p_image p_bitmapFactory p_textureFactory]
  (let [ l_image (volatile! p_image) l_bitmapFactory (volatile! p_bitmapFactory) l_textureFactory (volatile! p_textureFactory)]
        (OpenGLESImage/jinit_3 this @l_image @l_bitmapFactory @l_textureFactory) (jinitfields this)
        (JR/invoke this :jm_initVertices_0))
  this)

(defn jnew_3 [p_image p_bitmapFactory p_textureFactory ]
  (let [o (JR/alloc 'OpenGLESGL10Image)] (jinit_3 o p_image p_bitmapFactory p_textureFactory) o))

    
(defn jm_initVertices_0 [this]
  (let []
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 0.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 1.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 1.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 1.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 0.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 0.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 1.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_put_1 0.0)
        (JR/invoke (JR/fget this :textureVertexFloatBuffer) :jm_rewind_0)))

    
(defn jm_set_1 [this p_gl]
  (let [ l_gl (volatile! p_gl) l_gl10 (volatile! nil)]
        (vreset! l_gl10 @l_gl)
        (if (JR/invoke-super 'OpenGLESImage this :jm_initTexture_1 @l_gl10)
            (do
            (JR/invoke (JR/fget this :textureFactory) :jm_load_6 @l_gl10 (JR/sget 'GL10 "GL_TEXTURE_2D") 0 this 0 true)
            (JR/invoke @l_gl10 :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
            (JR/fset this :openGLESImageDraw (JR/fget this :realOpenGLESImageDraw))
            (JR/invoke (JR/scall 'OpenGLLogUtil :jm_getInstance_0) :jm_logError_2 @l_gl10 this)))))
(JR/signature 'OpenGLESGL10Image :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_drawRegion_9 [this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_viewHeight (volatile! p_viewHeight) l_x_src (volatile! p_x_src) l_y_src (volatile! p_y_src) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/invoke (JR/fget this :openGLESImageDraw) :jm_drawRegion_9 @l_gl @l_viewHeight @l_x_src @l_y_src @l_width @l_height @l_x @l_y @l_z)))
(JR/signature 'OpenGLESGL10Image :jm_drawRegion_9 "Ljavax/microedition/khronos/opengles/GL10;IFFFFIII" 'jm_drawRegion_9)

    
(defn jm_draw_4 [this p_gl p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/invoke (JR/fget this :openGLESImageDraw) :jm_draw_4 @l_gl @l_x @l_y @l_z)))
(JR/signature 'OpenGLESGL10Image :jm_draw_4 "Ljavax/microedition/khronos/opengles/GL10;III" 'jm_draw_4)



