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

;;This is not actually VBO impl
(ns OpenGLESGL11VBOImage (:require-macros [JR]))

(JR/register 'OpenGLESGL11VBOImage 'OpenGLESImage '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :glUtil nil)
  (JR/fdefault this :textureVertexFloatBuffer nil)
  (JR/fdefault this :regionRectangleFloatArray nil)
  (JR/fdefault this :regionRectangleVertexFloatBuffer nil)
  (JR/fdefault this :regionTextureRectangleFloatArray nil)
  (JR/fdefault this :regionTextureVertexFloatBuffer nil)
    (JR/fset this :glUtil (JR/scall 'GLUtil :jm_getInstance_0))
    (JR/fset this :textureVertexFloatBuffer (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 2)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0))
    (JR/fset this :regionRectangleFloatArray (JR/afrom "FLOAT" 1 [0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0 0.0]))
    (JR/fset this :regionRectangleVertexFloatBuffer (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 3)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0))
    (JR/fset this :regionTextureRectangleFloatArray (JR/anew "FLOAT" 1 8))
    (JR/fset this :regionTextureVertexFloatBuffer (JR/invoke (JR/invoke (java.nio.ByteBuffer/allocateDirect (JR/imul (JR/imul 4 4) 2)) :jm_order_1 (java.nio.ByteOrder/nativeOrder)) :jm_asFloatBuffer_0))
  this)

    
(defn jinit_3 [this p_image p_bitmapFactory p_textureFactory]
  (let [ l_image (volatile! p_image) l_bitmapFactory (volatile! p_bitmapFactory) l_textureFactory (volatile! p_textureFactory)]
        (OpenGLESImage/jinit_3 this @l_image @l_bitmapFactory @l_textureFactory) (jinitfields this)
        (JR/invoke this :jm_initVertices_0)
        (JR/invoke (JR/fget this :regionRectangleVertexFloatBuffer) :jm_put_1 (java.nio.FloatBuffer/wrap (JR/fget this :regionRectangleFloatArray)))
        (JR/invoke (JR/fget this :regionTextureVertexFloatBuffer) :jm_put_1 (java.nio.FloatBuffer/wrap (JR/fget this :regionTextureRectangleFloatArray))))
  this)

(defn jnew_3 [p_image p_bitmapFactory p_textureFactory ]
  (let [o (JR/alloc 'OpenGLESGL11VBOImage)] (jinit_3 o p_image p_bitmapFactory p_textureFactory) o))

    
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
            (JR/invoke (JR/scall 'OpenGLLogUtil :jm_getInstance_0) :jm_logError_2 @l_gl10 this)))))
(JR/signature 'OpenGLESGL11VBOImage :jm_set_1 "Ljavax/microedition/khronos/opengles/GL;" 'jm_set_1)

    
(defn jm_drawRegion_9 [this p_gl p_viewHeight p_x_src p_y_src p_width p_height p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_viewHeight (volatile! p_viewHeight) l_x_src (volatile! p_x_src) l_y_src (volatile! p_y_src) l_width (volatile! p_width) l_height (volatile! p_height) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 0 (JR/f32 @l_x))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 7 (JR/f32 (int (JR/unchecked-subtract @l_viewHeight @l_y))))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 1 (- (JR/aget* (JR/fget this :regionRectangleFloatArray) 7) @l_height))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 3 (JR/add (JR/f32 @l_x) @l_width))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 4 (JR/aget* (JR/fget this :regionRectangleFloatArray) 1))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 6 (JR/f32 @l_x))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 9 (JR/aget* (JR/fget this :regionRectangleFloatArray) 3))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 10 (JR/aget* (JR/fget this :regionRectangleFloatArray) 7))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 0 (/ (double @l_x_src) (JR/f32 (JR/invoke this :jm_getWidth_0))))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 1 (/ (double (JR/add @l_y_src @l_height)) (JR/f32 (JR/invoke this :jm_getHeight_0))))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 2 (/ (double (JR/add @l_x_src @l_width)) (JR/f32 (JR/invoke this :jm_getWidth_0))))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 3 (JR/aget* (JR/fget this :regionTextureRectangleFloatArray) 1))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 4 (JR/aget* (JR/fget this :regionTextureRectangleFloatArray) 0))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 5 (/ (double @l_y_src) (JR/f32 (JR/invoke this :jm_getHeight_0))))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 6 (JR/aget* (JR/fget this :regionTextureRectangleFloatArray) 2))
        (JR/aset* (JR/fget this :regionTextureRectangleFloatArray) 7 (JR/aget* (JR/fget this :regionTextureRectangleFloatArray) 5))
        (JR/invoke (JR/fget this :glUtil) :jm_position_2 (JR/fget this :regionRectangleVertexFloatBuffer) 0)
        (JR/invoke @l_gl :jm_glVertexPointer_4 3 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget this :regionRectangleVertexFloatBuffer))
        (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
        (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
        (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget this :openGLESImageProperties) :textureID))
        (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
        (JR/invoke (JR/fget this :glUtil) :jm_position_2 (JR/fget this :regionTextureVertexFloatBuffer) 0)
        (JR/invoke @l_gl :jm_glTexCoordPointer_4 2 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget this :regionTextureVertexFloatBuffer))
        (JR/invoke @l_gl :jm_glDrawArrays_3 (JR/sget 'GL10 "GL_TRIANGLE_STRIP") 0 4)
        (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
        (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
        (JR/invoke @l_gl :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))))
(JR/signature 'OpenGLESGL11VBOImage :jm_drawRegion_9 "Ljavax/microedition/khronos/opengles/GL10;IFFFFIII" 'jm_drawRegion_9)

    
(defn jm_draw_4 [this p_gl p_x p_y p_z]
  (let [ l_gl (volatile! p_gl) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z)]
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 0 (JR/f32 @l_x))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 7 (JR/f32 (int (JR/unchecked-subtract (JR/invoke (JR/scall 'DisplayInfoSingleton :jm_getInstance_0) :jm_getLastHeight_0) @l_y))))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 1 (- (JR/aget* (JR/fget this :regionRectangleFloatArray) 7) (JR/f32 (JR/invoke this :jm_getHeight_0))))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 3 (JR/f32 (int (JR/unchecked-add @l_x (JR/invoke this :jm_getWidth_0)))))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 4 (JR/aget* (JR/fget this :regionRectangleFloatArray) 1))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 6 (JR/f32 @l_x))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 9 (JR/aget* (JR/fget this :regionRectangleFloatArray) 3))
        (JR/aset* (JR/fget this :regionRectangleFloatArray) 10 (JR/aget* (JR/fget this :regionRectangleFloatArray) 7))
        (JR/invoke (JR/fget this :glUtil) :jm_position_2 (JR/fget this :regionRectangleVertexFloatBuffer) 0)
        (JR/invoke @l_gl :jm_glVertexPointer_4 3 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget this :regionRectangleVertexFloatBuffer))
        (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
        (JR/invoke @l_gl :jm_glEnable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))
        (JR/invoke @l_gl :jm_glBindTexture_2 (JR/sget 'GL10 "GL_TEXTURE_2D") (JR/fget (JR/fget this :openGLESImageProperties) :textureID))
        (JR/invoke @l_gl :jm_glEnableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
        (JR/invoke (JR/fget this :glUtil) :jm_position_2 (JR/fget this :textureVertexFloatBuffer) 0)
        (JR/invoke @l_gl :jm_glTexCoordPointer_4 2 (JR/sget 'GL10 "GL_FLOAT") 0 (JR/fget this :textureVertexFloatBuffer))
        (JR/invoke @l_gl :jm_glDrawArrays_3 (JR/sget 'GL10 "GL_TRIANGLE_STRIP") 0 4)
        (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_VERTEX_ARRAY"))
        (JR/invoke @l_gl :jm_glDisableClientState_1 (JR/sget 'GL10 "GL_TEXTURE_COORD_ARRAY"))
        (JR/invoke @l_gl :jm_glDisable_1 (JR/sget 'GL10 "GL_TEXTURE_2D"))))
(JR/signature 'OpenGLESGL11VBOImage :jm_draw_4 "Ljavax/microedition/khronos/opengles/GL10;III" 'jm_draw_4)



