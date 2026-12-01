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
;; package admin.tags

(ns AbTagData (:require-macros [JR]))

(JR/register 'AbTagData nil '[])

(def jsv_PARENT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_PARENT [] (JR/ensure-init jclinit-state jclinit) @jsv_PARENT)
(defn jstatic_set_PARENT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PARENT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_PARENT "TAG_PARENT")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbTagData)] (jinit_0 o) o))



