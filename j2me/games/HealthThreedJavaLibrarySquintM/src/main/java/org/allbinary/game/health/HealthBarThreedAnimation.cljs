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
;; package org.allbinary.game.health

(ns HealthBarThreedAnimation (:require-macros [JR]))

(JR/register 'HealthBarThreedAnimation 'HealthBarAnimation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :rectangle nil)
  (JR/fdefault this :basicColorFactory nil)
  (JR/fdefault this :object3dProcessor nil)
    (JR/fset this :basicColorFactory (JR/scall 'BasicColorFactory :jm_getInstance_0))
    (JR/fset this :object3dProcessor (JR/invoke (JR/scall 'Object3dProcessorUtil :jm_getInstance_0) :jm_getInstanceObject3dProcessor_0))
  this)

    
(defn jinit_2 [this p_layerInterface p_location]
  (let [ l_layerInterface (volatile! p_layerInterface) l_location (volatile! p_location)]
        (HealthBarAnimation/jinit_2 this @l_layerInterface @l_location) (jinitfields this)
        (JR/fset this :basicColor (JR/fget (JR/fget this :basicColorFactory) :GREEN))
        (JR/fset this :colorP (JR/invoke (JR/fget this :basicColor) :jm_intValue_0))
        (JR/fset this :rectangle (Rectangle/jnew_5 0 0 1 1 (JR/fget this :basicColor)))
        (JR/invoke (JR/fget this :rectangle) :jm_setDoubleSidedEnabled_1 true)
        (JR/invoke (JR/fget this :rectangle) :jm_setNormalsEnabled_1 false)
        (JR/invoke (JR/fget this :rectangle) :jm_setTexturesEnabled_1 false))
  this)

(defn jnew_2 [p_layerInterface p_location ]
  (let [o (JR/alloc 'HealthBarThreedAnimation)] (jinit_2 o p_layerInterface p_location) o))

    
(defn jm_updateColor_0 [this]
  (let [ l_colorBufferList (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_colorBufferList (JR/invoke (JR/invoke (JR/fget this :rectangle) :jm_getVertices_0) :jm_getColor4BufferList_0))
        (vreset! l_size (JR/invoke @l_colorBufferList :jm_size_0))
        (do (vreset! l_index @l_size)
            (JR/jfor false false (>= (JR/vinc l_index -1 :int false) 0) (do )
            (JR/invoke @l_colorBufferList :jm_set_2 @l_index (JR/fget this :basicColor))))))

    
(defn jm_updateSize_0 [this]
  (let [ l_number3dBufferList (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_segsH (volatile! nil) l_segsW (volatile! nil) l_row (volatile! nil) l_col (volatile! nil) l_w (volatile! nil) l_h (volatile! nil) l_width5 (volatile! nil) l_height5 (volatile! nil) l_index (volatile! nil)]
        (vreset! l_number3dBufferList (JR/invoke (JR/invoke (JR/fget this :rectangle) :jm_getVertices_0) :jm_getPointsOnFacesNumber3dBufferList_0))
        (vreset! l_width (JR/fget this :x2))
        (vreset! l_height (* (JR/fget this :thickness) 2))
        (vreset! l_segsH 1)
        (vreset! l_segsW 1)
        (vreset! l_row 0)
        (vreset! l_col 0)
        (vreset! l_w (JR/f32 (JR/idiv @l_width @l_segsW)))
        (vreset! l_h (JR/f32 (JR/idiv @l_height @l_segsH)))
        (vreset! l_width5 (/ (double (JR/f32 @l_width)) 2.0))
        (vreset! l_height5 (/ (double (JR/f32 @l_height)) 2.0))
        (vreset! l_index 0)
        (do (vreset! l_row 0)
            (JR/jfor false false (<= @l_row @l_segsH) (do (JR/vinc l_row 1 :int false))
            (do (vreset! l_col 0)
                (JR/jfor false false (<= @l_col @l_segsW) (do (JR/vinc l_col 1 :int false))
                (JR/invoke @l_number3dBufferList :jm_set_4 (JR/vinc l_index 1 :int true) (- (* (JR/f32 @l_col) @l_w) @l_width5) (- (* (JR/f32 @l_row) @l_h) @l_height5) 0.0)))))))

    
(defn jm_onHealthChange_1 [this p_newX2]
  (let [ l_newX2 (volatile! p_newX2)]
        (JR/invoke-super 'HealthBarAnimation this :jm_onHealthChange_1 @l_newX2)
        (JR/invoke this :jm_updateColor_0)
        (JR/invoke this :jm_updateSize_0)))
(JR/signature 'HealthBarThreedAnimation :jm_onHealthChange_1 "I" 'jm_onHealthChange_1)

    
(defn jm_paintThreedXYZ_4 [this p_graphics p_x p_y p_z]
  (let [ l_graphics (volatile! p_graphics) l_x (volatile! p_x) l_y (volatile! p_y) l_z (volatile! p_z) l_openGLESGraphics (volatile! nil) l_gl (volatile! nil) l_viewPosition (volatile! nil) l_positionNumber3d (volatile! nil)]
        (vreset! l_openGLESGraphics @l_graphics)
        (vreset! l_gl (JR/invoke @l_openGLESGraphics :jm_getGl10_0))
        (vreset! l_viewPosition (JR/invoke (JR/fget this :allbinaryLayer) :jm_getViewPosition_0))
        (vreset! l_positionNumber3d (JR/invoke (JR/fget this :rectangle) :jm_getPosition_0))
        (JR/fset @l_positionNumber3d :x (- (JR/f32 (JR/invoke @l_viewPosition :jm_getX_0))))
        (JR/fset @l_positionNumber3d :z (- (JR/f32 (JR/invoke @l_viewPosition :jm_getY_0))))
        (JR/fset @l_positionNumber3d :y (JR/f32 (int (JR/unchecked-add (JR/invoke @l_viewPosition :jm_getZ_0) (JR/invoke (JR/fget this :allbinaryLayer) :jm_getHeight_0)))))
        (JR/invoke (JR/fget this :object3dProcessor) :jm_drawObject_2 @l_gl (JR/fget this :rectangle))))
(JR/signature 'HealthBarThreedAnimation :jm_paintThreedXYZ_4 "Ljavax/microedition/lcdui/Graphics;III" 'jm_paintThreedXYZ_4)



