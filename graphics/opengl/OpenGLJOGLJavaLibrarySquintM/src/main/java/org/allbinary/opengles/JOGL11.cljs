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

;;JOGLEToKhronosGL11
(ns JOGL11 (:require-macros [JR]))

(JR/register 'JOGL11 'JOGL10 '[GL11])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :gl11 nil)
  this)

    
(defn jinit_1 [this p_gl]
  (let [ l_gl (volatile! p_gl)]
        (jinit_2 this @l_gl @l_gl))
  this)

(defn jnew_1 [p_gl ]
  (let [o (JR/alloc 'JOGL11)] (jinit_1 o p_gl) o))

    
(defn jinit_2 [this p_gl p_gl2]
  (let [ l_gl (volatile! p_gl) l_gl2 (volatile! p_gl2)]
        (JOGL10/jinit_2 this @l_gl @l_gl2) (jinitfields this)
        (JR/fset this :gl11 (JR/invoke this :jm_getJOGLGL_0)))
  this)

(defn jnew_2 [p_gl p_gl2 ]
  (let [o (JR/alloc 'JOGL11)] (jinit_2 o p_gl p_gl2) o))

    
(defn jm_glBindBuffer_2 [this p_target p_buffer]
  (let [ l_target (volatile! p_target) l_buffer (volatile! p_buffer)]
        (JR/invoke (JR/fget this :gl11) :jm_glBindBuffer_2 @l_target @l_buffer)))
(JR/signature 'JOGL11 :jm_glBindBuffer_2 "II" 'jm_glBindBuffer_2)

    
(defn jm_glBufferData_4 [this p_target p_size p_data p_usage]
  (let [ l_target (volatile! p_target) l_size (volatile! p_size) l_data (volatile! p_data) l_usage (volatile! p_usage)]
        (JR/invoke (JR/fget this :gl11) :jm_glBufferData_4 @l_target @l_size @l_data @l_usage)))
(JR/signature 'JOGL11 :jm_glBufferData_4 "IILjava/nio/Buffer;I" 'jm_glBufferData_4)

    
(defn jm_glBufferSubData_4 [this p_target p_offset p_size p_data]
  (let [ l_target (volatile! p_target) l_offset (volatile! p_offset) l_size (volatile! p_size) l_data (volatile! p_data)]
        (JR/invoke (JR/fget this :gl11) :jm_glBufferSubData_4 @l_target @l_offset @l_size @l_data)))
(JR/signature 'JOGL11 :jm_glBufferSubData_4 "IIILjava/nio/Buffer;" 'jm_glBufferSubData_4)

    
(defn jm_glClipPlanef_3 [this p_plane p_equation p_offset]
  (let [ l_plane (volatile! p_plane) l_equation (volatile! p_equation) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glClipPlanef_3 @l_plane @l_equation @l_offset)))
(JR/signature 'JOGL11 :jm_glClipPlanef_3 "I[FI" 'jm_glClipPlanef_3)

    
(defn jm_glClipPlanef_2 [this p_plane p_equation]
  (let [ l_plane (volatile! p_plane) l_equation (volatile! p_equation)]
        (JR/invoke (JR/fget this :gl11) :jm_glClipPlanef_2 @l_plane @l_equation)))
(JR/signature 'JOGL11 :jm_glClipPlanef_2 "ILjava/nio/FloatBuffer;" 'jm_glClipPlanef_2)

    
(defn jm_glColor4ub_4 [this p_red p_green p_blue p_alpha]
  (let [ l_red (volatile! p_red) l_green (volatile! p_green) l_blue (volatile! p_blue) l_alpha (volatile! p_alpha)]
        (JR/invoke (JR/fget this :gl11) :jm_glColor4ub_4 @l_red @l_green @l_blue @l_alpha)))
(JR/signature 'JOGL11 :jm_glColor4ub_4 "BBBB" 'jm_glColor4ub_4)

    
(defn jm_glColorPointer_4 [this p_size p_type p_stride p_offset]
  (let [ l_size (volatile! p_size) l_type (volatile! p_type) l_stride (volatile! p_stride) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glColorPointer_4 @l_size @l_type @l_stride @l_offset)))
(JR/signature 'JOGL11 :jm_glColorPointer_4 "IIII" 'jm_glColorPointer_4)

    
(defn jm_glDeleteBuffers_3 [this p_n p_buffers p_offset]
  (let [ l_n (volatile! p_n) l_buffers (volatile! p_buffers) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glDeleteBuffers_3 @l_n @l_buffers @l_offset)))
(JR/signature 'JOGL11 :jm_glDeleteBuffers_3 "I[II" 'jm_glDeleteBuffers_3)

    
(defn jm_glDeleteBuffers_2 [this p_n p_buffers]
  (let [ l_n (volatile! p_n) l_buffers (volatile! p_buffers)]
        (JR/invoke (JR/fget this :gl11) :jm_glDeleteBuffers_2 @l_n @l_buffers)))
(JR/signature 'JOGL11 :jm_glDeleteBuffers_2 "ILjava/nio/IntBuffer;" 'jm_glDeleteBuffers_2)

    
(defn jm_glDrawElements_4 [this p_mode p_count p_type p_offset]
  (let [ l_mode (volatile! p_mode) l_count (volatile! p_count) l_type (volatile! p_type) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glDrawElements_4 @l_mode @l_count @l_type @l_offset)))
(JR/signature 'JOGL11 :jm_glDrawElements_4 "IIII" 'jm_glDrawElements_4)

    
(defn jm_glGenBuffers_3 [this p_n p_buffers p_offset]
  (let [ l_n (volatile! p_n) l_buffers (volatile! p_buffers) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGenBuffers_3 @l_n @l_buffers @l_offset)))
(JR/signature 'JOGL11 :jm_glGenBuffers_3 "I[II" 'jm_glGenBuffers_3)

    
(defn jm_glGenBuffers_2 [this p_n p_buffers]
  (let [ l_n (volatile! p_n) l_buffers (volatile! p_buffers)]
        (JR/invoke (JR/fget this :gl11) :jm_glGenBuffers_2 @l_n @l_buffers)))
(JR/signature 'JOGL11 :jm_glGenBuffers_2 "ILjava/nio/IntBuffer;" 'jm_glGenBuffers_2)

    
(defn jm_glGetBufferParameteriv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetBufferParameteriv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetBufferParameteriv_4 "II[II" 'jm_glGetBufferParameteriv_4)

    
(defn jm_glGetBufferParameteriv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetBufferParameteriv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetBufferParameteriv_3 "IILjava/nio/IntBuffer;" 'jm_glGetBufferParameteriv_3)

    
(defn jm_glGetClipPlanef_3 [this p_pname p_eqn p_offset]
  (let [ l_pname (volatile! p_pname) l_eqn (volatile! p_eqn) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetClipPlanef_3 @l_pname @l_eqn @l_offset)))
(JR/signature 'JOGL11 :jm_glGetClipPlanef_3 "I[FI" 'jm_glGetClipPlanef_3)

    
(defn jm_glGetClipPlanef_2 [this p_pname p_eqn]
  (let [ l_pname (volatile! p_pname) l_eqn (volatile! p_eqn)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetClipPlanef_2 @l_pname @l_eqn)))
(JR/signature 'JOGL11 :jm_glGetClipPlanef_2 "ILjava/nio/FloatBuffer;" 'jm_glGetClipPlanef_2)

    
(defn jm_glGetFloatv_3 [this p_pname p_params p_offset]
  (let [ l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetFloatv_3 @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetFloatv_3 "I[FI" 'jm_glGetFloatv_3)

    
(defn jm_glGetFloatv_2 [this p_pname p_params]
  (let [ l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetFloatv_2 @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetFloatv_2 "ILjava/nio/FloatBuffer;" 'jm_glGetFloatv_2)

    
(defn jm_glGetLightfv_4 [this p_light p_pname p_params p_offset]
  (let [ l_light (volatile! p_light) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetLightfv_4 @l_light @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetLightfv_4 "II[FI" 'jm_glGetLightfv_4)

    
(defn jm_glGetLightfv_3 [this p_light p_pname p_params]
  (let [ l_light (volatile! p_light) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetLightfv_3 @l_light @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetLightfv_3 "IILjava/nio/FloatBuffer;" 'jm_glGetLightfv_3)

    
(defn jm_glGetMaterialfv_4 [this p_face p_pname p_params p_offset]
  (let [ l_face (volatile! p_face) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetMaterialfv_4 @l_face @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetMaterialfv_4 "II[FI" 'jm_glGetMaterialfv_4)

    
(defn jm_glGetMaterialfv_3 [this p_face p_pname p_params]
  (let [ l_face (volatile! p_face) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetMaterialfv_3 @l_face @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetMaterialfv_3 "IILjava/nio/FloatBuffer;" 'jm_glGetMaterialfv_3)

    
(defn jm_glGetTexEnviv_4 [this p_env p_pname p_params p_offset]
  (let [ l_env (volatile! p_env) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexEnviv_4 @l_env @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetTexEnviv_4 "II[II" 'jm_glGetTexEnviv_4)

    
(defn jm_glGetTexEnviv_3 [this p_env p_pname p_params]
  (let [ l_env (volatile! p_env) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexEnviv_3 @l_env @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetTexEnviv_3 "IILjava/nio/IntBuffer;" 'jm_glGetTexEnviv_3)

    
(defn jm_glGetTexParameterfv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexParameterfv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetTexParameterfv_4 "II[FI" 'jm_glGetTexParameterfv_4)

    
(defn jm_glGetTexParameterfv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexParameterfv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetTexParameterfv_3 "IILjava/nio/FloatBuffer;" 'jm_glGetTexParameterfv_3)

    
(defn jm_glGetTexParameteriv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexParameteriv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glGetTexParameteriv_4 "II[II" 'jm_glGetTexParameteriv_4)

    
(defn jm_glGetTexParameteriv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glGetTexParameteriv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glGetTexParameteriv_3 "IILjava/nio/IntBuffer;" 'jm_glGetTexParameteriv_3)

    
(defn jm_glIsBuffer_1 [this p_buffer]
  (let [ l_buffer (volatile! p_buffer)]
        (JR/invoke (JR/fget this :gl11) :jm_glIsBuffer_1 @l_buffer)))
(JR/signature 'JOGL11 :jm_glIsBuffer_1 "I" 'jm_glIsBuffer_1)

    
(defn jm_glIsEnabled_1 [this p_cap]
  (let [ l_cap (volatile! p_cap)]
        (JR/invoke (JR/fget this :gl11) :jm_glIsEnabled_1 @l_cap)))
(JR/signature 'JOGL11 :jm_glIsEnabled_1 "I" 'jm_glIsEnabled_1)

    
(defn jm_glIsTexture_1 [this p_texture]
  (let [ l_texture (volatile! p_texture)]
        (JR/invoke (JR/fget this :gl11) :jm_glIsTexture_1 @l_texture)))
(JR/signature 'JOGL11 :jm_glIsTexture_1 "I" 'jm_glIsTexture_1)

    
(defn jm_glNormalPointer_3 [this p_type p_stride p_offset]
  (let [ l_type (volatile! p_type) l_stride (volatile! p_stride) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glNormalPointer_3 @l_type @l_stride @l_offset)))
(JR/signature 'JOGL11 :jm_glNormalPointer_3 "III" 'jm_glNormalPointer_3)

    
(defn jm_glPointParameterf_2 [this p_pname p_param]
  (let [ l_pname (volatile! p_pname) l_param (volatile! p_param)]
        (JR/invoke (JR/fget this :gl11) :jm_glPointParameterf_2 @l_pname @l_param)))
(JR/signature 'JOGL11 :jm_glPointParameterf_2 "IF" 'jm_glPointParameterf_2)

    
(defn jm_glPointParameterfv_3 [this p_pname p_params p_offset]
  (let [ l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glPointParameterfv_3 @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glPointParameterfv_3 "I[FI" 'jm_glPointParameterfv_3)

    
(defn jm_glPointParameterfv_2 [this p_pname p_params]
  (let [ l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glPointParameterfv_2 @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glPointParameterfv_2 "ILjava/nio/FloatBuffer;" 'jm_glPointParameterfv_2)

    
(defn jm_glTexCoordPointer_4 [this p_size p_type p_stride p_offset]
  (let [ l_size (volatile! p_size) l_type (volatile! p_type) l_stride (volatile! p_stride) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexCoordPointer_4 @l_size @l_type @l_stride @l_offset)))
(JR/signature 'JOGL11 :jm_glTexCoordPointer_4 "IIII" 'jm_glTexCoordPointer_4)

    
(defn jm_glTexEnvi_3 [this p_target p_pname p_param]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_param (volatile! p_param)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexEnvi_3 @l_target @l_pname @l_param)))
(JR/signature 'JOGL11 :jm_glTexEnvi_3 "III" 'jm_glTexEnvi_3)

    
(defn jm_glTexEnviv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexEnviv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glTexEnviv_4 "II[II" 'jm_glTexEnviv_4)

    
(defn jm_glTexEnviv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexEnviv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glTexEnviv_3 "IILjava/nio/IntBuffer;" 'jm_glTexEnviv_3)

    
(defn jm_glTexParameterfv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameterfv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glTexParameterfv_4 "II[FI" 'jm_glTexParameterfv_4)

    
(defn jm_glTexParameterfv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameterfv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glTexParameterfv_3 "IILjava/nio/FloatBuffer;" 'jm_glTexParameterfv_3)

    
(defn jm_glTexParameteri_3 [this p_target p_pname p_param]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_param (volatile! p_param)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameteri_3 @l_target @l_pname @l_param)))
(JR/signature 'JOGL11 :jm_glTexParameteri_3 "III" 'jm_glTexParameteri_3)

    
(defn jm_glTexParameteriv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameteriv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glTexParameteriv_4 "II[II" 'jm_glTexParameteriv_4)

    
(defn jm_glTexParameteriv_3 [this p_target p_pname p_params]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameteriv_3 @l_target @l_pname @l_params)))
(JR/signature 'JOGL11 :jm_glTexParameteriv_3 "IILjava/nio/IntBuffer;" 'jm_glTexParameteriv_3)

    
(defn jm_glTexParameterxv_4 [this p_target p_pname p_params p_offset]
  (let [ l_target (volatile! p_target) l_pname (volatile! p_pname) l_params (volatile! p_params) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glTexParameteriv_4 @l_target @l_pname @l_params @l_offset)))
(JR/signature 'JOGL11 :jm_glTexParameterxv_4 "II[II" 'jm_glTexParameterxv_4)

    
(defn jm_glVertexPointer_4 [this p_size p_type p_stride p_offset]
  (let [ l_size (volatile! p_size) l_type (volatile! p_type) l_stride (volatile! p_stride) l_offset (volatile! p_offset)]
        (JR/invoke (JR/fget this :gl11) :jm_glVertexPointer_4 @l_size @l_type @l_stride @l_offset)))
(JR/signature 'JOGL11 :jm_glVertexPointer_4 "IIII" 'jm_glVertexPointer_4)



