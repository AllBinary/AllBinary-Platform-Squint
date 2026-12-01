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
;; package org.allbinary.globals

(ns FREEBLISKET_PATH_GLOBALS (:require-macros [JR]))

(JR/register 'FREEBLISKET_PATH_GLOBALS nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (FREEBLISKET_PATH_GLOBALS/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :INSTALLPATH nil)
  (JR/fdefault this :XSLPATH nil)
  (JR/fdefault this :TEMPLATEPATH nil)
  (JR/fdefault this :STYLEPATH nil)
  (JR/fdefault this :THEMEPATH nil)
  (JR/fdefault this :DBINITPATH nil)
  (JR/fdefault this :LINEDATAPATH nil)
  (JR/fdefault this :CONFIGURATIONPATH nil)
  (JR/fdefault this :USERCONFIGURATIONPATH nil)
  (JR/fdefault this :CONTEXTCONFIGURATIONPATH nil)
  (JR/fdefault this :LICENSEERRORPAGE nil)
  (JR/fdefault this :ERRORPAGE nil)
    (JR/fset this :TEMPLATEPATH (str (JR/s "template") (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    (JR/fset this :STYLEPATH (str (JR/s (str (JR/s (JR/fget this :TEMPLATEPATH)) (JR/s "style"))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    (JR/fset this :THEMEPATH (str (JR/s (str (JR/s (JR/fget this :STYLEPATH)) (JR/s "theme"))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    (JR/fset this :DBINITPATH (str (JR/s (str (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH)) (JR/s "db"))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    (JR/fset this :LINEDATAPATH (str (JR/s (str (JR/s (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH)) (JR/s "lineData"))) (JR/s (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))))
    (JR/fset this :LICENSEERRORPAGE "LicensingError.jsp")
    (JR/fset this :ERRORPAGE "Error.jsp")
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (FREEBLISKET_PATH_GLOBALS/jstatic_instance)))

    
(defn jinit_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 "install")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :INSTALLPATH (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'PATH_GLOBALS :jm_getInstance_0) :INIT_PATH))
        (JR/invoke @l_stringBuffer :jm_append_1 "views")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :XSLPATH (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 "configuration")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :CONFIGURATIONPATH (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CONFIGURATIONPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 "user")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :USERCONFIGURATIONPATH (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :CONFIGURATIONPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 "context")
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'AbPathData :jm_getInstance_0) :SEPARATOR))
        (JR/fset this :CONTEXTCONFIGURATIONPATH (JR/to-string-of @l_stringBuffer))
        (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'FREEBLISKET_PATH_GLOBALS)] (jinit_0 o) o))



