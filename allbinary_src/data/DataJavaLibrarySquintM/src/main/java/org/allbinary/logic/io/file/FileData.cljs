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

(ns FileData (:require-macros [JR]))

(JR/register 'FileData nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FileData/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :NAME nil)
  (JR/fdefault this :ISFILE nil)
  (JR/fdefault this :ISDIRECTORY nil)
  (JR/fdefault this :ISHIDDEN nil)
  (JR/fdefault this :ISABSOLUTE nil)
  (JR/fdefault this :ROOT_NAME nil)
  (JR/fdefault this :PATH nil)
  (JR/fdefault this :ABSOLUTE_PATH nil)
  (JR/fdefault this :CANONICAL_PATH nil)
  (JR/fdefault this :PARENT nil)
  (JR/fdefault this :MINLEN 0)
  (JR/fdefault this :MAXLEN 0)
  (JR/fdefault this :MAXIMAGEFILESIZE 0)
  (JR/fdefault this :MINIMAGEFILESIZE 0)
  (JR/fdefault this :MAXDOWNLOADABLEFILESIZE 0)
  (JR/fdefault this :MINDOWNLOADABLEFILESIZE 0)
    (JR/fset this :NAME "FILE_NAME")
    (JR/fset this :ISFILE "FILE_ISFILE")
    (JR/fset this :ISDIRECTORY "FILE_ISDIRECTORY")
    (JR/fset this :ISHIDDEN "FILE_ISHIDDEN")
    (JR/fset this :ISABSOLUTE "FILE_ISABSOLUTE")
    (JR/fset this :ROOT_NAME "FILE_ROOT_NAME")
    (JR/fset this :PATH "FILE_PATH")
    (JR/fset this :ABSOLUTE_PATH "FILE_ABSOLUTE_PATH")
    (JR/fset this :CANONICAL_PATH "FILE_CANONICAL_PATH")
    (JR/fset this :PARENT "FILE_PARENT")
    (JR/fset this :MINLEN 1)
    (JR/fset this :MAXLEN 120)
    (JR/fset this :MAXIMAGEFILESIZE 1048576)
    (JR/fset this :MINIMAGEFILESIZE 32)
    (JR/fset this :MAXDOWNLOADABLEFILESIZE (JR/imul 1048576 20))
    (JR/fset this :MINDOWNLOADABLEFILESIZE 1)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FileData/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FileData)] (jinit_0 o) o))



