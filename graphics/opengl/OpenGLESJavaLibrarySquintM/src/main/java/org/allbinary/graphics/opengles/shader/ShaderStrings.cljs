;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2025 AllBinary 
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
;; package org.allbinary.graphics.opengles.shader

(ns ShaderStrings (:require-macros [JR]))

(JR/register 'ShaderStrings nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (ShaderStrings/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NO_PROGRAM_HANDLE nil)
  (JR/fdefault this :UNIFORM_BLOCK_HANDLE nil)
  (JR/fdefault this :UNIFORM_HANDLE nil)
  (JR/fdefault this :UNIFORM_ATTRIBUTE_HANDLE nil)
    (JR/fset this :NO_PROGRAM_HANDLE "No program handle")
    (JR/fset this :UNIFORM_BLOCK_HANDLE "Uniform Block Handle: ")
    (JR/fset this :UNIFORM_HANDLE "Uniform Handle: ")
    (JR/fset this :UNIFORM_ATTRIBUTE_HANDLE "Uniform Attribute Handle: ")
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'ShaderStrings)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (ShaderStrings/jstatic_instance)))



