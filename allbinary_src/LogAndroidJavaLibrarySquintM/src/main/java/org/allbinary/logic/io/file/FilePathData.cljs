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
;; package org.allbinary.logic.io.file

(ns FilePathData (:require-macros [JR]))

(JR/register 'FilePathData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FilePathData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :SEPARATORCHAR \u0000)
  (JR/fdefault this :PATH_START nil)
    (JR/fset this :SEPARATORCHAR java.io.File/separatorChar)
    (JR/fset this :PATH_START java.io.File/separator)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FilePathData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (if (== (JR/c2i java.io.File/separatorChar) (JR/c2i \\))
            (do
            (JR/fset this :PATH_START (str (JR/s java.io.File/separator) (JR/s java.io.File/separator))))))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FilePathData)] (jinit_0 o) o))



