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
;; package org.allbinary.opengles

(ns GLUtil (:require-macros [JR]))

(JR/register 'GLUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (GLUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :BYTES_PER_FLOAT 0)
  (JR/fdefault this :NULL_FLOAT_BUFFER nil)
    (JR/fset this :BYTES_PER_FLOAT 4)
    (JR/fset this :NULL_FLOAT_BUFFER (JR/invoke (java.nio.ByteBuffer/allocateDirect 0) :jm_asFloatBuffer_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'GLUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (GLUtil/jstatic_instance)))

    
(defn jm_makeFloatBuffer3_3 [this p_p_a p_p_b p_p_c]
  (let [ l_p_a (volatile! p_p_a) l_p_b (volatile! p_p_b) l_p_c (volatile! p_p_c) l_b (volatile! nil) l_buffer (volatile! nil)]
        (vreset! l_b (java.nio.ByteBuffer/allocateDirect (JR/imul 3 (JR/fget this :BYTES_PER_FLOAT))))
        (JR/invoke @l_b :jm_order_1 (java.nio.ByteOrder/nativeOrder))
        (vreset! l_buffer (JR/invoke @l_b :jm_asFloatBuffer_0))
        (JR/invoke @l_buffer :jm_put_1 @l_p_a)
        (JR/invoke @l_buffer :jm_put_1 @l_p_b)
        (JR/invoke @l_buffer :jm_put_1 @l_p_c)
        (JR/invoke this :jm_position_2 @l_buffer 0)
        @l_buffer))
(JR/signature 'GLUtil :jm_makeFloatBuffer3_3 "FFF" 'jm_makeFloatBuffer3_3)

    
(defn jm_makeFloatBuffer4_4 [this p_p_a p_p_b p_p_c p_p_d]
  (let [ l_p_a (volatile! p_p_a) l_p_b (volatile! p_p_b) l_p_c (volatile! p_p_c) l_p_d (volatile! p_p_d) l_b (volatile! nil) l_buffer (volatile! nil)]
        (vreset! l_b (java.nio.ByteBuffer/allocateDirect (JR/imul 4 (JR/fget this :BYTES_PER_FLOAT))))
        (JR/invoke @l_b :jm_order_1 (java.nio.ByteOrder/nativeOrder))
        (vreset! l_buffer (JR/invoke @l_b :jm_asFloatBuffer_0))
        (JR/invoke @l_buffer :jm_put_1 @l_p_a)
        (JR/invoke @l_buffer :jm_put_1 @l_p_b)
        (JR/invoke @l_buffer :jm_put_1 @l_p_c)
        (JR/invoke @l_buffer :jm_put_1 @l_p_d)
        (JR/invoke this :jm_position_2 @l_buffer 0)
        @l_buffer))
(JR/signature 'GLUtil :jm_makeFloatBuffer4_4 "FFFF" 'jm_makeFloatBuffer4_4)

    
(defn jm_makeFloatBuffer_1 [this p_byteBuffer]
  (let [ l_byteBuffer (volatile! p_byteBuffer) l_b (volatile! nil) l_buffer (volatile! nil) l_unsigned (volatile! nil) l_v (volatile! nil)]
        (vreset! l_b (java.nio.ByteBuffer/allocateDirect (* (JR/invoke @l_byteBuffer :jm_limit_0) (JR/fget this :BYTES_PER_FLOAT))))
        (JR/invoke @l_b :jm_order_1 (java.nio.ByteOrder/nativeOrder))
        (vreset! l_buffer (JR/invoke @l_b :jm_asFloatBuffer_0))
        (vreset! l_unsigned 0)
        (vreset! l_v 0.0)
        (JR/jwhile false false (JR/invoke @l_byteBuffer :jm_hasRemaining_0)
            (vreset! l_unsigned (bit-and (JR/i32 (JR/invoke @l_byteBuffer :jm_get_0)) (int 0xFF)))
            (vreset! l_v (/ (double (JR/f32 @l_unsigned)) 255.0))
            (JR/invoke @l_buffer :jm_put_1 @l_v))
        (JR/invoke this :jm_position_2 @l_buffer 0)
        @l_buffer))
(JR/signature 'GLUtil :jm_makeFloatBuffer_1 "Ljava/nio/ByteBuffer;" 'jm_makeFloatBuffer_1)

    
(defn jm_position_2 [this p_buffer p_newPosition]
  (let [ l_buffer (volatile! p_buffer) l_newPosition (volatile! p_newPosition)]
        (JR/invoke @l_buffer :jm_position_1 @l_newPosition)))
(JR/signature 'GLUtil :jm_position_2 "Ljava/nio/Buffer;I" 'jm_position_2)

    
(defn jm_rotateUVs_4 [this p_uvs p_angleDegrees p_pivotU p_pivotV]
  (let [ l_uvs (volatile! p_uvs) l_angleDegrees (volatile! p_angleDegrees) l_pivotU (volatile! p_pivotU) l_pivotV (volatile! p_pivotV) l_angleRad (volatile! nil) l_cosA (volatile! nil) l_sinA (volatile! nil) l_u (volatile! nil) l_v (volatile! nil) l_du (volatile! nil) l_dv (volatile! nil) l_ru (volatile! nil) l_rv (volatile! nil) l_i (volatile! nil)]
        (vreset! l_angleRad (java.lang.Math/toRadians (double (double (JR/c2i @l_angleDegrees)))))
        (vreset! l_cosA (java.lang.Math/cos (double @l_angleRad)))
        (vreset! l_sinA (java.lang.Math/sin (double @l_angleRad)))
        (do (vreset! l_i 0)
            (JR/jfor false false (< @l_i (JR/alen @l_uvs)) (do (vreset! l_i (int (JR/unchecked-add @l_i 2))))
            (vreset! l_u (JR/aget* @l_uvs @l_i))
            (vreset! l_v (JR/aget* @l_uvs (int (JR/unchecked-add @l_i 1))))
            (vreset! l_du (- @l_u @l_pivotU))
            (vreset! l_dv (- @l_v @l_pivotV))
            (vreset! l_ru (JR/add (JR/f32 (- (* (double (JR/c2i @l_du)) @l_cosA) (* (double (JR/c2i @l_dv)) @l_sinA))) @l_pivotU))
            (vreset! l_rv (JR/add (JR/f32 (JR/add (* (double (JR/c2i @l_du)) @l_sinA) (* (double (JR/c2i @l_dv)) @l_cosA))) @l_pivotV))
            (JR/aset* @l_uvs @l_i @l_ru)
            (JR/aset* @l_uvs (int (JR/unchecked-add @l_i 1)) @l_rv)))))
(JR/signature 'GLUtil :jm_rotateUVs_4 "[FFFF" 'jm_rotateUVs_4)



