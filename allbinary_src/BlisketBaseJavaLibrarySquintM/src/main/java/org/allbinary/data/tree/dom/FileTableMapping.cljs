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
;; package org.allbinary.data.tree.dom

(ns FileTableMapping (:require-macros [JR]))

(JR/register 'FileTableMapping nil '[TableMappingInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :file nil)
  this)

    
(defn jinit_1 [this p_file]
  (let [ l_file (volatile! p_file)]
    nil (jinitfields this)
        (JR/fset this :file @l_file))
  this)

(defn jnew_1 [p_file ]
  (let [o (JR/alloc 'FileTableMapping)] (jinit_1 o p_file) o))

    
(defn jm_getKey_0 [this]
  (let []
        (JR/invoke (JR/fget this :file) :jm_getPath_0)))

    
(defn jm_toVector_0 [this]
  (let [ l_filePropertyVector (volatile! nil)]
        (vreset! l_filePropertyVector (BasicArrayListD/jnew_0))
        (JR/invoke @l_filePropertyVector :jm_add_1 (JR/invoke (JR/fget this :file) :jm_getAbsolutePath_0))
        (JR/invoke @l_filePropertyVector :jm_add_1 (JR/invoke (JR/fget this :file) :jm_getCanonicalPath_0))
        (JR/invoke @l_filePropertyVector :jm_add_1 (JR/invoke (JR/fget this :file) :jm_getName_0))
        (JR/invoke @l_filePropertyVector :jm_add_1 (JR/invoke (JR/fget this :file) :jm_getParent_0))
        (JR/invoke @l_filePropertyVector :jm_add_1 (JR/invoke (JR/fget this :file) :jm_getPath_0))
        @l_filePropertyVector))

    
(defn jm_toHashMap_0 [this]
  (let [ l_filePropertyHashMap (volatile! nil) l_pathData (volatile! nil) l_pathUtil (volatile! nil) l_rootFileName (volatile! nil) l_fileData (volatile! nil)]
        (vreset! l_filePropertyHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
        (vreset! l_pathUtil (JR/scall 'PathUtil :jm_getInstance_0))
        (vreset! l_rootFileName (JR/invoke @l_pathData :jm_getNameFromPath_1 (JR/invoke @l_pathUtil :jm_getWithoutExtension_1 (JR/invoke (JR/fget this :file) :jm_getPath_0))))
        (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ROOT_NAME) @l_rootFileName)
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ISFILE) (JR/to-string-of (JR/s (JR/invoke (JR/fget this :file) :jm_isFile_0))))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ISDIRECTORY) (JR/to-string-of (JR/s (JR/invoke (JR/fget this :file) :jm_isDirectory_0))))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ISHIDDEN) (JR/to-string-of (JR/s (JR/invoke (JR/fget this :file) :jm_isHidden_0))))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ISABSOLUTE) (JR/to-string-of (JR/s (JR/invoke (JR/fget this :file) :jm_isAbsolute_0))))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :ABSOLUTE_PATH) (JR/invoke (JR/fget this :file) :jm_getAbsolutePath_0))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :CANONICAL_PATH) (JR/invoke (JR/fget this :file) :jm_getCanonicalPath_0))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :NAME) (JR/invoke (JR/fget this :file) :jm_getName_0))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :PARENT) (JR/invoke (JR/fget this :file) :jm_getParent_0))
        (JR/invoke @l_filePropertyHashMap :jm_put_2 (JR/fget @l_fileData :PATH) (JR/invoke (JR/fget this :file) :jm_getPath_0))
        @l_filePropertyHashMap))



