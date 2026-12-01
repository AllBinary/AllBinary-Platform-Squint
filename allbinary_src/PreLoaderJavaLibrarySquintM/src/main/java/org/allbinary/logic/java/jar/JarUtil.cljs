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
;; package org.allbinary.logic.java.jar

(ns JarUtil (:require-macros [JR]))

(JR/register 'JarUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :jarURL nil)
  this)

    
(defn jinit_1 [this p_jarURL]
  (let [ l_jarURL (volatile! p_jarURL)]
    nil (jinitfields this)
        (JR/fset this :jarURL @l_jarURL))
  this)

(defn jnew_1 [p_jarURL ]
  (let [o (JR/alloc 'JarUtil)] (jinit_1 o p_jarURL) o))

    
(defn jm_show_0 [this]
  (let [ l_cache (volatile! nil) l_conn (volatile! nil) l_jis (volatile! nil) l_entry (volatile! nil) l_offset (volatile! nil) l_i (volatile! nil) l_newcache (volatile! nil) l_tmp (volatile! nil) l_ex (volatile! nil)]
        (vreset! l_cache (JR/anew "BYTE" 1 1024))
        (try (do
            (vreset! l_conn (JR/invoke (JR/fget this :jarURL) :jm_openConnection_0))
            (vreset! l_jis (JR/jvm-new java.util.jar.JarInputStream (JR/invoke @l_conn :jm_getInputStream_0)))
            (JR/jwhile true false true
                (vreset! l_entry (JR/invoke @l_jis :jm_getNextJarEntry_0))
                (if (some? @l_entry)
                    (do
                    (if (not (JR/invoke @l_entry :jm_isDirectory_0))
                        (do
                        (vreset! l_offset 0)
                        (vreset! l_i 0)
                        (JR/jwhile false false (not (JR/eq (vreset! l_i (JR/invoke @l_jis :jm_read_3 @l_cache @l_offset (int (JR/unchecked-subtract (JR/alen @l_cache) @l_offset)))) (int (JR/unchecked-negate (JR/c2i 1)))))
                            (vreset! l_offset (int (JR/unchecked-add @l_offset @l_i)))
                            (if (>= @l_offset (JR/alen @l_cache))
                                (do
                                (vreset! l_newcache (JR/anew "BYTE" 1 (int (JR/unchecked-add (JR/alen @l_cache) 1024))))
                                (JR/arraycopy @l_cache 0 @l_newcache 0 (JR/alen @l_cache))
                                (vreset! l_cache @l_newcache))))
                        (vreset! l_tmp (JR/anew "BYTE" 1 @l_offset))
                        (JR/arraycopy @l_cache 0 @l_tmp 0 @l_offset)
                        (JR/println* (JR/invoke @l_entry :jm_getName_0)))))
                    (do
                    (JR/jbreak)))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.IOException) (do (vreset! l_ex je)
            (JR/eprintln @l_ex)
            (JR/invoke @l_ex :jm_printStackTrace_0)) :else (throw jt)))))))

    
(defn jm_main_1 [p_args]
  (let [this nil l_args (volatile! p_args)]
        (JR/invoke (JarUtil/jnew_1 (JR/jvm-new java.net.URL "file:///G:/mnt/bc/mydev/working/j2me/MiniSpaceWars/MiniSpaceWars/dist/MiniSpaceWars.jar")) :jm_show_0)))



